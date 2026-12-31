class A {
  [HttpGet("a")]
  [Produces("json")]
  public int X() { return 1; }

  public int Y() { return 2; }
}
