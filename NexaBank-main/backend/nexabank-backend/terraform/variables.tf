variable "aws_region" {
  description = "AWS region to deploy resources"
  type        = string
  default     = "us-east-1"
}

variable "ami_id" {
  description = "Ubuntu 22.04 LTS AMI ID (us-east-1 free tier)"
  type        = string
  default     = "ami-0c7217cdde317cfec"
}

variable "public_key_path" {
  description = "Path to your SSH public key"
  type        = string
  default     = "~/.ssh/id_rsa.pub"
}

variable "private_key_path" {
  description = "Path to your SSH private key (for provisioner)"
  type        = string
  default     = "~/.ssh/id_rsa"
}

variable "project_name" {
  description = "Project name tag"
  type        = string
  default     = "banking-microservices"
}
