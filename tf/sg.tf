resource "sg" "s" {
  ingress {
    from = 80
    cidr = "0.0.0.0/0"
  }
  ingress {
    from = 443
    cidr = "0.0.0.0/0"
  }
  ingress {
    from = 22
    cidr = "10.0.0.0/8"
  }
}
