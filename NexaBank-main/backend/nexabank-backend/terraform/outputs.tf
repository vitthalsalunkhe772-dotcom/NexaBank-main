output "server_public_ip" {
  description = "Public IP of the banking server"
  value       = aws_eip.banking_eip.public_ip
}

output "server_public_dns" {
  description = "Public DNS of the banking server"
  value       = aws_instance.banking_server.public_dns
}

output "api_gateway_url" {
  description = "URL to access the API Gateway"
  value       = "http://${aws_eip.banking_eip.public_ip}:8083"
}

output "jenkins_url" {
  description = "URL to access Jenkins"
  value       = "http://${aws_eip.banking_eip.public_ip}:8080"
}

output "grafana_url" {
  description = "URL to access Grafana dashboard"
  value       = "http://${aws_eip.banking_eip.public_ip}:3000"
}

output "prometheus_url" {
  description = "URL to access Prometheus"
  value       = "http://${aws_eip.banking_eip.public_ip}:9090"
}

output "ssh_command" {
  description = "SSH command to connect to the server"
  value       = "ssh -i ~/.ssh/id_rsa ubuntu@${aws_eip.banking_eip.public_ip}"
}
