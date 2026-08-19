
resource "aws_instance" "keycloak" {
  count = var.enable_keycloak_instance ? 1 : 0

  ami                    = "ami-05912a7f61e93e4d3" # OLD data.aws_ami.amazon_linux_2.id
  instance_type          = var.keycloak_instance_type
  subnet_id              = aws_subnet.private[count.index].id    # Lo pongo en pública pero deberíamos probar en privada
  vpc_security_group_ids = [aws_security_group.backend_sg.id]  # pongo backend
  iam_instance_profile   = aws_iam_instance_profile.ec2.id

  tags = merge(
    local.common_tags,
    tomap({
      "Name" = "keycloak${count.index}-${local.vpc_name}"
    })
  )
}

output "keycloak_instance_id" {
  value = var.enable_keycloak_instance ? aws_instance.keycloak[0].id : ""
}