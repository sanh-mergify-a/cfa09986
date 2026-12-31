resource "sg" "s" {
  ingress {
    from = 22
    cidr = "0.0.0.0/0"
  }
}
