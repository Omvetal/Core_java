class Demo
{
	public static void main(String args[])
	{
		try
		{
			Class.forName("Test");
		}
		catch(ClassNotFoundException cnfe)
		{
			cnfe.printStackTrace();
		}
		System.out.println("End of Program");
	}
}