class A {
  [HttpGet("a")]
  [Authorize(Roles = "admin")]
  public int X() { return 1; }

  public int Y() { return 2; }
}
