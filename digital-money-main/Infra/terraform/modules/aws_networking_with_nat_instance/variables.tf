#########
# AWS  VARIABLES
#########

variable "profile" {
    type = string
    description = "El perfil de AWS para utilizar en esta cuenta"
    default = "PROFILE_INEXISTENTE"

}


#########
# VPC VARIABLES
#########

# Nombre del entorno.
variable "env" {
  description = "unique environment/stage name"
  type        = string
}

# Nombre del prefijo de la vpc (prefix-env)
variable "vpc_name_prefix" {
  description = "prefix for establishing uniqueness between VPCs in same account"
  default     = "digitalmoney"
}

# Nombre custom de la VPC, si no se diligencia usa el nombre "prefx-vpc"
variable "custom_vpc_name" {
  description = "overrides the default naming structure (prefix-env) for VPC creation"
  default     = ""
}

# Bloque CIDR para la VPC
variable "cidr_block" {
  description = "The CIDR block for VPC to use"
  default     = ""
  type        = string
  validation {
    condition     = can(regex("^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$", var.cidr_block))
    error_message = "Invalid CIDR provided, try the format 10.X.0.0 where X is a number betweeen 1 and 253."
  }
}

locals {
  # nombre final para la VPC
  vpc_name          = var.custom_vpc_name != "" ? var.custom_vpc_name : "${var.vpc_name_prefix}-${var.env}"
  
  # Nombre final para la NAT
  nat_instance_name = "nat-instance-${local.vpc_name}"

  # crea un bloque CIDR si no se proporciona 
  cidr_block = var.cidr_block != "" ? "${var.cidr_block}/16" : "10.1.0.0/16"

  # separa el CIDR proporcionado por el usuario en 4 subnets de /24
  cidr_split      = flatten(cidrsubnets(local.cidr_block, 8, 8, 8, 8)) # Crea un arreglo con 4 cidrs
  public_subnets  = slice(local.cidr_split, 0, 2)                      # extrae los dos cidrs del arreglo para public subnet
  private_subnets = slice(local.cidr_split, 2, 4)                      # extaer los dos cidrs finales del arreglo para private subnet

  common_tags = {
    environment = var.env
    managed-by  = "terraform"
    vpc-name    = local.vpc_name
  }
}


##########
# END VPC VARIABLES
##########



##########
# NAT INSTANCE VARIABLES
########## 

# Cantidad de instancias a lanzar para el Nat Instance
variable "nat_instance_count" {
  description = "number of NAT instances to provision"
  default     = 1
}

# Tipo de máquina que será la NAT instance
variable "nat_instance_type" {
  description = "low-cost instance type for NAT instance"
  default     = "t4g.nano"
}

##########
# END NAT INSTANCE VARIABLES
##########


##########
# KEYCLOAK
##########

# Tipo de máquina que será la NAT instance
variable "keycloak_instance_type" {
  description = "instance for keycloak"
  default     = "t2.micro"
}

variable "enable_keycloak_instance" {
  description = "Creates a Keycloak Instance"
  default     = true
}

##########
# END KEYCLOAK
##########

##########
# JUMPBOX
##########

variable "enable_jumpbox_instance" {
  description = "Creates jumpbox instance to validate NAT instance functionality"
  default     = true
}


##########
# END JUMPBOX
##########