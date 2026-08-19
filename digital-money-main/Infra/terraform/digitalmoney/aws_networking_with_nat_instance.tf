module "vpc" {
  source                  = "../modules/aws_networking_with_nat_instance"
  env                     = var.env
  cidr_block              = var.cidr_block
  enable_jumpbox_instance = false
  enable_keycloak_instance = true
  profile                 = var.profile
}



variable "profile" {
  type        = string
  description = "El nombre del perfil de la cuenta de AWS local con permsisos de adminstrador. Puedes setearlo como variable de entorno como TF_VAR_profile"
}

variable "env" {
  type        = string
  description = "El nombre del entorno al que vamos a desplegar. Puedes setearlo como variable de entorno como TF_VAR_profile"
     validation {
    condition     = contains(["dev", "prod","stg"], var.env)
    error_message = "Must be either \"dev\"  \"prod\" \"stg\"."
  }
}


variable "cidr_block" {
  type        = string
  description = "El bloque CIDR para la VPC. Puedes pasarlo como variable de entorno con TF_VAR_cidr_block"

}



###########
# Outputs #
###########


output "vpc_id" {
    value = "${module.vpc.vpc_id}"
}