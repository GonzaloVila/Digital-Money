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



source "amazon-ebs" "nat-instance-ami" {

  assume_role {
    role_arn     = "arn:aws:iam::933916524267:role/AdministratorRoleForUsers"
    session_name = "PACKER_BUILD"
  }

  # AWS AMI source
  source_ami = "ami-081dc0707789c2daf" # Amazon Linux 2 LTS Arm64 Kernel 5.10 AMI 2.0.20221004.0 arm64 HVM gp2


  # AWS EC2 Parameters  // parámetros de la instancia a lanzar
  ami_name      = "digitalmoney-nat-instance-ami-${regex_replace(timestamp(), "[- TZ:]", "")}"
  instance_type = "t4g.nano"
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
  name = "nat-instance-ami"
  sources = [
    "source.amazon-ebs.nat-instance-ami"
  ]

  
   provisioner "ansible" {
      playbook_file = "./playbook.yml"
      use_proxy = false
    }
    /*
    Se requiere esto en el ~/.ssh/config para evitar error al conectar el ansible
    Host 127.0.0.1
    HostKeyAlgorithms +ssh-rsa
    PubkeyAcceptedKeyTypes +ssh-rsa
    */



}