class Demo
{
	public static void main(String args[])
	{
		int c=0;
		try
		{
			int a = Integer.parseInt(args[0]);
			int b = Integer.parseInt(args[1]);
			c = a/b;
		}
		catch(ArrayIndexOutOfBoundsException aioob)
		{
			System.out.println("Please enter atleast 2 values");
		}
		catch(ArithmeticException ae)
		{
			System.out.println("b should be non zero");
		}
		catch(NumberFormatException nfe)
		{
			System.out.println("Both values should integer");
		}
		catch(Exception e)
		{
			System.out.println("Ab kuch nahi ho sakta");
		}
		System.out.println(c);
	}
}


