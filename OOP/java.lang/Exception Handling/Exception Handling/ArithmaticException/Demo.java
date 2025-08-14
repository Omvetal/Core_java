class Demo
{
	public static void main(String args[])
	{
		int a = 10;
		int result=0;
		for(int i=-10; i<10; i++)
		{
			try
			{
				result = a/i;
			}
			catch(ArithmeticException ae)
			{
				System.out.println(ae.getMessage());
				System.out.println("i Should be non zero value");
			}
			System.out.println(result);
		}
		System.out.println("1");
		System.out.println("2");
		System.out.println("3");
		System.out.println("4");
		System.out.println("5");
	}
}