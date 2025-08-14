interface Shape 
{
    void area();
    void perimeter();
}

class Circle implements Shape 
{
    int radius;
    double area, perimeter;
	Circle(int radius) 
	{
        this.radius = radius;
    }
	public void area() 
	{
        area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
	public void perimeter() 
	{
        perimeter = 2 * 3.14 * radius;
        System.out.println("Perimeter of Circle: " + perimeter);
    }
}

class Triangle implements Shape 
{
    int base, height, s1, s2, s3;
    double area; 
	int perimeter;
	Triangle(int base, int height, int s1, int s2, int s3) 
	{
        this.base = base;
        this.height = height;
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }
	public void area() 
	{
        area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
	public void perimeter() 
	{
        perimeter = s1 + s2 + s3;
        System.out.println("Perimeter of Triangle: " + perimeter);
    }
}

class Square implements Shape 
{
    int side;
    int area, perimeter;
	Square(int side) 
	{
        this.side = side;
    }
	public void area() 
	{
        area = side * side;
        System.out.println("Area of Square: " + area);
    }
	public void perimeter() 
	{
        perimeter = 4 * side;
        System.out.println("Perimeter of Square: " + perimeter);
    }
}

class Rectangle implements Shape 
{
    int length, breadth;
    int area, perimeter;
	Rectangle(int length, int breadth) 
	{
        this.length = length;
        this.breadth = breadth;
    }
	public void area() 
	{
        area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
	public void perimeter() 
	{
        perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }
}

class Sample 
{
    public static void main(String args[]) 
	{
        Shape[] s1 = new Shape[4];
		s1[0] = new Circle(30);
        s1[1] = new Triangle(10, 20, 10, 15, 20); 
        s1[2] = new Square(50);
        s1[3] = new Rectangle(20, 40);

        for (int i = 0; i < 4; i++) 
		{
            s1[i].area();
        }
		for (int i = 0; i < 4; i++) 
		{
            s1[i].perimeter();
        }
    }
}
