import java.io.BufferedReader;
import java.io.InputStreamReader;
class demo
{
	public static void main(String  args[]) throws Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter the first value");
		int a = Integer.parseInt(br.readLine());
		
		System.out.println("Enter the second value");
		int b = Integer.parseInt(br.readLine());
		
		System.out.println(a+b);
	}
}