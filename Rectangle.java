class Rectangle extends Shape {
    double width, height;
    public Rectangle(double width, double height) { this.width = width; this.height = height; }
    @Override
    double calculateArea() { return width * height; }
}