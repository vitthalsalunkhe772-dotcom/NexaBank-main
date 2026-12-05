# ─────────────────────────────────────────────────────────
# Provider
# ─────────────────────────────────────────────────────────
terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
  required_version = ">= 1.3.0"
}

provider "aws" {
  region = var.aws_region
}

# ─────────────────────────────────────────────────────────
# Key Pair — use your existing SSH key
# ─────────────────────────────────────────────────────────
resource "aws_key_pair" "banking_key" {
  key_name   = "banking-key"
  public_key = file(var.public_key_path)
}

# ─────────────────────────────────────────────────────────
# VPC + Subnet + Internet Gateway
# ─────────────────────────────────────────────────────────
resource "aws_vpc" "banking_vpc" {
  cidr_block           = "10.0.0.0/16"
  enable_dns_hostnames = true
  enable_dns_support   = true

  tags = { Name = "banking-vpc" }
}

resource "aws_internet_gateway" "banking_igw" {
  vpc_id = aws_vpc.banking_vpc.id
  tags   = { Name = "banking-igw" }
}

resource "aws_subnet" "banking_subnet" {
  vpc_id                  = aws_vpc.banking_vpc.id
  cidr_block              = "10.0.1.0/24"
  availability_zone       = "${var.aws_region}a"
  map_public_ip_on_launch = true

  tags = { Name = "banking-subnet" }
}

resource "aws_route_table" "banking_rt" {
  vpc_id = aws_vpc.banking_vpc.id

  route {
    cidr_block = "0.0.0.0/0"
    gateway_id = aws_internet_gateway.banking_igw.id
  }

  tags = { Name = "banking-rt" }
}

resource "aws_route_table_association" "banking_rta" {
  subnet_id      = aws_subnet.banking_subnet.id
  route_table_id = aws_route_table.banking_rt.id
}

# ─────────────────────────────────────────────────────────
# Security Group — open ports for all services + Jenkins
# ─────────────────────────────────────────────────────────
resource "aws_security_group" "banking_sg" {
  name        = "banking-sg"
  description = "Security group for banking microservices"
  vpc_id      = aws_vpc.banking_vpc.id

  # SSH
  ingress {
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # API Gateway
  ingress {
    from_port   = 8083
    to_port     = 8083
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Jenkins
  ingress {
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Grafana
  ingress {
    from_port   = 3000
    to_port     = 3000
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Prometheus
  ingress {
    from_port   = 9090
    to_port     = 9090
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # All microservices (8080-8103)
  ingress {
    from_port   = 8084
    to_port     = 8103
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # All outbound
  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = { Name = "banking-sg" }
}

# ─────────────────────────────────────────────────────────
# EC2 Instance — t2.micro (free tier)
# ─────────────────────────────────────────────────────────
resource "aws_instance" "banking_server" {
  ami                    = var.ami_id
  instance_type          = "t2.micro"
  key_name               = aws_key_pair.banking_key.key_name
  subnet_id              = aws_subnet.banking_subnet.id
  vpc_security_group_ids = [aws_security_group.banking_sg.id]

  root_block_device {
    volume_size = 30
    volume_type = "gp2"
  }

  user_data = <<-USERDATA
    #!/bin/bash
    set -e

    # Update system
    apt-get update -y
    apt-get upgrade -y

    # Install Docker
    apt-get install -y apt-transport-https ca-certificates curl gnupg lsb-release git
    curl -fsSL https://download.docker.com/linux/ubuntu/gpg | gpg --dearmor -o /usr/share/keyrings/docker-archive-keyring.gpg
    echo "deb [arch=amd64 signed-by=/usr/share/keyrings/docker-archive-keyring.gpg] https://download.docker.com/linux/ubuntu $(lsb_release -cs) stable" | tee /etc/apt/sources.list.d/docker.list > /dev/null
    apt-get update -y
    apt-get install -y docker-ce docker-ce-cli containerd.io

    # Install Docker Compose
    curl -SL https://github.com/docker/compose/releases/download/v2.24.0/docker-compose-linux-x86_64 -o /usr/local/bin/docker-compose
    chmod +x /usr/local/bin/docker-compose

    # Add ubuntu user to docker group
    usermod -aG docker ubuntu

    # Install Java 21 (for Jenkins agent)
    apt-get install -y openjdk-21-jdk

    # Start Docker
    systemctl enable docker
    systemctl start docker

    echo "Server setup complete" > /home/ubuntu/setup_done.txt
  USERDATA

  tags = {
    Name        = "banking-server"
    Environment = "production"
    Project     = "banking-microservices"
  }
}

# ─────────────────────────────────────────────────────────
# Elastic IP — static public IP that never changes
# ─────────────────────────────────────────────────────────
resource "aws_eip" "banking_eip" {
  instance = aws_instance.banking_server.id
  domain   = "vpc"
  tags     = { Name = "banking-eip" }
}
