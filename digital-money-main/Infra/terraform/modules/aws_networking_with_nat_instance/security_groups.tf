

resource "aws_security_group" "backend_sg" {
  name        = "backend_sg-${local.vpc_name}"
  description = "${local.vpc_name} backend instances security group"
  vpc_id      = aws_vpc.main.id

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = merge(
    local.common_tags,
    tomap({
      "Name" = "backend_sg-${local.vpc_name}"
    })
  )
}

