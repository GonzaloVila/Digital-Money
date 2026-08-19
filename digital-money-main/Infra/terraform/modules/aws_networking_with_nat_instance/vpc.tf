

#######
# VPC #
#######

resource "aws_vpc" "main" {
  cidr_block           = local.cidr_block
  enable_dns_support   = "true"
  enable_dns_hostnames = "true" # Asignar dns a instancias públicas

  tags = merge(
    local.common_tags,
    tomap({ "Name" = "${local.vpc_name}" })
  )

}



#########################
# Public VPC Networking #
#########################

# Internet Gateway

resource "aws_internet_gateway" "igw" {
  vpc_id = aws_vpc.main.id

  tags = merge(
    local.common_tags,
    tomap({
      "Name"         = "igw-${local.vpc_name}"
      "network-type" = "public"
    })
  )
}
# Route table Public. Enlazada al IGW

resource "aws_route_table" "public" {
  vpc_id = aws_vpc.main.id

  route {
    cidr_block = "0.0.0.0/0"
    gateway_id = aws_internet_gateway.igw.id
  }


  tags = merge(
    local.common_tags,
    tomap({
      "Name"         = "public-${local.vpc_name}"
      "network-type" = "public"
    })
  )
}

# Subnet pública

resource "aws_subnet" "public" {

  # aplicar este recurso la cantidad de veces como subnets existan
  count = length(local.public_subnets)

  vpc_id            = aws_vpc.main.id
  cidr_block        = local.public_subnets[count.index]
  availability_zone = data.aws_availability_zones.available.names[count.index]


  tags = merge(
    local.common_tags,
    tomap({
      "Name"         = "public${count.index}-${local.vpc_name}"
      "network-type" = "public"
    })
  )
}

# Asociaón entre subnet(s) pública(s) y tabla de ruteo pública

resource "aws_route_table_association" "public" {
  count = length(aws_subnet.public[*].id)

  subnet_id      = aws_subnet.public[count.index].id
  route_table_id = aws_route_table.public.id
}





##########################
# Private VPC Networking #
##########################

# Route Table privada. Asociada a la instancia NAT INSTANCE

resource "aws_route_table" "private" {
  count = var.nat_instance_count

  vpc_id = aws_vpc.main.id

  route {
    cidr_block  = "0.0.0.0/0"
    # instance_id = aws_instance.nat[count.index].id
    # network_interface_id = var.nat_instance_count > 1 ? aws_instance.nat[count.index].network_interface_id:aws_instance.nat[0].network_interface_id
    network_interface_id = var.nat_instance_count > 1 ? data.aws_instance.nat[count.index].network_interface_id : data.aws_instance.nat[0].network_interface_id
  }


  tags = merge(
    local.common_tags,
    tomap({
      "Name"         = "private${count.index}-${local.vpc_name}"
      "network-type" = "private"
    })
  )
}

# Subnet privada

resource "aws_subnet" "private" {
  count = length(local.private_subnets)

  vpc_id            = aws_vpc.main.id
  cidr_block        = local.private_subnets[count.index]
  availability_zone = data.aws_availability_zones.available.names[count.index]


  tags = merge(
    local.common_tags,
    tomap({
      "Name"         = "private${count.index}-${local.vpc_name}"
      "network-type" = "private"
    })
  )
}

# Asociación entre subnet privada y tabla de ruteo privada

resource "aws_route_table_association" "private" {
  count = length(aws_subnet.private[*].id)

  subnet_id      = aws_subnet.private[count.index].id


# Asociar las
  route_table_id = var.nat_instance_count > 1 ? aws_route_table.private[count.index].id:aws_route_table.private[0].id
}



###########
# Outputs #
###########

# Ids de las subnets privadas
output "private_subnet_ids" {
  value = aws_subnet.private[*].id
}

# Ids de las subnets públicas
output "public_subnet_ids" {
  value = aws_subnet.public[*].id
}
#  Id de la VPC
output "vpc_id" {
  value = aws_vpc.main.id
}