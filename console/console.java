class Demo
{
	public static void main(String args[])
	{
		java.io.Console cns = System.console();
		System.out.println("Enter the user_name : ");
		System.out.println(cns.readLine());
		System.out.println("Enter Password : ");
		System.out.println(cns.readPassword());
	}
}


