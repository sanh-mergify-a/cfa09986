export class C {
  @Get("a")
  @UseGuards(Admin)
  a() { return 1; }

  @Get("b")
  b() { return 2; }
}
