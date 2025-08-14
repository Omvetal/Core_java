class Demo
{
	void fun()
	{
		int a=10;
		class Test
		{
			void gun()
			{
				System.out.println("Inner class is running");
				//System.out.println(a);
			}
		}
		Test t = new Test();
		t.gun();
		a++;
		System.out.println(a);
	}
}
class Ahe
{
	public static void main(String args[])
	{
		Demo d = new Demo();
		d.fun();
	}
}