class Demo
{
	int a;
	int b;
	Demo(int a, int b)
	{
		this.a = a;
		this.b = b;
	}
	
	public boolean equals(Object obj)
	{
		if(this == obj)
		{
			return true;
		}
		else if(obj instanceof Demo)
		{
			Demo dobj = (Demo) obj;
			return(this.a == dobj.a && this.b == dobj.b);
		}
		return false;
	}
	
	public static void main(String args[])
	{
		Demo d1 = new Demo(10,20);
		Demo d2 = new Demo(10,20);
		System.out.println(d1==d2);
	
		Integer i1 = 10;
		Integer i2 = 10;
		System.out.println(i1==i2);
		
		Integer i3 = 200;
        Integer i4 = 200;
        System.out.println(i3 == i4);  // False because integers caches bet -128 to 127
	}
}
class Test
{
	public static void main(String args[])
	{
		Demo d1 = new Demo(10,20);
		Demo d2 = new Demo(10,20);
		
		System.out.println(d1==d2);     // it checks the references
		
		System.out.println(d1.equals(d2));    // it checks the values
	}
}
