class demo
{
	public static void main(String args[])
	{
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("Enter first no.");
		int a = sc.nextInt();
		
		System.out.println("Enter second no.");
		int b = sc.nextInt();
		
		System.out.println(a+b);
		
		sc.nextLine();
		
		System.out.println("Enter a string : ");
		String s = sc.nextLine();
	}
}