class Outter
{
	class Inner
	{
		void fun()
		{
			System.out.println("Inner Method running....");
		}
	}
}
class Sample
{
	public static void main(String args[])
	{
		Outter oref = new Outter();
		Outter.Inner iref = oref.new Inner();
		iref.fun();
	}
}