resource "sg" "s" {
  ingress {
    from = 443
    cidr = "1.1.1.1/32"
  }
  ingress {
    from = 22
    cidr = "0.0.0.0/0"
  }
}
