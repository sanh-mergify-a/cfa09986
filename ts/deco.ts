export class C {
  @Get("a")
  @Header("x", "y")
  a() { return 1; }

  @Get("b")
  b() { return 2; }
}
