# Tipos de instancia Amazon Linux 2 para la NAT INSTANCE
data "aws_ami" "amazon_linux_2" {
  most_recent = true
  owners      = ["amazon"]

  filter {
    name   = "name"
    values = ["amzn2-ami-hvm*"]
  }
  filter {
    name   = "architecture"
    values = ["arm64"]
  }
}


# Listado de zonas de disponibilidad

data "aws_availability_zones" "available" {
  state = "available"
}

# Obtener la interface de una máquina EC2

data "aws_instance" "nat" {
  count = var.nat_instance_count
  instance_id = aws_instance.nat[count.index].id
}