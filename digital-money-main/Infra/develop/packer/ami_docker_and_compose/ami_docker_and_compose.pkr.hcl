packer {
  required_plugins {
    amazon = {
      version = ">=1.1.1"
      source  = "github.com/hashicorp/amazon"

    }
  }
}

variable "profile" {
    type = string
    default = "PROFILE_INEXISTENTE"
}



source "amazon-ebs" "keycloak-ami" {

  assume_role {
    role_arn     = "arn:aws:iam::933916524267:role/AdministratorRoleForUsers"
    session_name = "PACKER_BUILD"
  }

  # AWS AMI source
  source_ami = "ami-09d3b3274b6c5d4aa" # Amazon Linux 2 AMI (HVM) - Kernel 5.10, SSD Volume Type


  # AWS EC2 Parameters  // parámetros de la instancia a lanzar
  ami_name      = "digitalmoney-keycloak-ami-${regex_replace(timestamp(), "[- TZ:]", "")}"
  instance_type = "t2.micro"
  region        = "us-east-1"
  profile       = var.profile

  # provisioning connection parameters
  communicator         = "ssh"
  ssh_username         = "ec2-user"
  ssh_interface        = "session_manager"
  iam_instance_profile = "AmazonSSMManagedInstanceCoreForEc2"
  
  /*
  # cuando necesitamos acceder sin SSM
  ssh_certificate_file = "~/Downloads/digitalmoney.pem"
  ssh_bastion_host = "44.202.84.41"
  ssh_bastion_agent_auth = true
  shh_bastion_username = "ec2-user"
  */

}


build {
  name = "keycloak-ami"
  sources = [
    "source.amazon-ebs.keycloak-ami"
  ]

  
  provisioner "shell" {
    inline = [
      "sleep 30",
      "sudo yum update -y",
      "sudo amazon-linux-extras install docker",
      "sudo service docker start",
      "sudo systemctl enable docker",
      "sudo usermod -a -G docker ec2-user",
      "sudo curl -L \"https://github.com/docker/compose/releases/download/v2.12.2/docker-compose-$(uname -s)-$(uname -m)\" -o /usr/local/bin/docker-compose",
      "sudo chmod +x /usr/local/bin/docker-compose"
    ]
  }
  
}