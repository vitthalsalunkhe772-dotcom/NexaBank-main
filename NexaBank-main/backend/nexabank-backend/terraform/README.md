# Terraform — AWS Infrastructure Setup

## What this creates
- VPC with public subnet
- EC2 t2.micro instance (FREE TIER — Ubuntu 22.04)
- Security group with all required ports open
- Elastic IP (static public IP)
- Auto-installs Docker + Docker Compose on the server

## Prerequisites
1. AWS Account (free tier at aws.amazon.com)
2. AWS CLI installed: https://aws.amazon.com/cli/
3. Terraform installed: https://developer.hashicorp.com/terraform/install
4. SSH key pair on your machine

## Step by step

### 1. Configure AWS credentials
```bash
aws configure
# Enter your AWS Access Key ID
# Enter your AWS Secret Access Key
# Region: us-east-1
# Output: json
```

### 2. Generate SSH key (if you don't have one)
```bash
ssh-keygen -t rsa -b 4096 -f ~/.ssh/id_rsa
```

### 3. Copy tfvars example
```bash
cp terraform.tfvars.example terraform.tfvars
```

### 4. Initialize Terraform
```bash
terraform init
```

### 5. Preview what will be created
```bash
terraform plan
```

### 6. Create the infrastructure
```bash
terraform apply
# Type: yes
```

### 7. Get your server IP
```bash
terraform output server_public_ip
terraform output ssh_command
```

### 8. SSH into your server
```bash
ssh -i ~/.ssh/id_rsa ubuntu@YOUR_IP
```

### 9. Deploy your app on the server
```bash
# On the server:
git clone https://github.com/YOUR_USERNAME/YOUR_REPO.git
cd YOUR_REPO
docker-compose up -d
```

## Destroy everything (avoid AWS charges)
```bash
terraform destroy
```
