interface Vehicle
{
	void brakes();
	void engine();
}
abstract class Bus implements Vehicle
{
	public void brakes()
	{
		System.out.println("Brakes applied");
	}   
}
class Volvo extends Bus
{
	public void brakes()
	{
		System.out.println("Brakes applied");
	}   
	public void engine()
	{
		System.out.println("Volvo Engine");
	}
}
class College extends Bus
{
	public void brakes()
	{
		System.out.println("Brakes applied");
	}   
	public void engine()
	{
		System.out.println("College Engine");
	}
}
class Laalpari extends Bus
{
	public void brakes()
	{
		System.out.println("Brakes applied");
	}   
	public void engine()
	{
		System.out.println("Laalpari Engine");
	}
}
class Sample
{
	public static void main(String args[])
	{
		Bus[] b1 = new Bus[3];
		b1[0] = new Volvo();
		b1[1] = new College();
		b1[2] = new Laalpari();
		
		for(int i=0; i<3; i++)
		{
			b1[i].brakes();
		}
		for(int i=0; i<3; i++)
		{
			b1[i].engine();
		}
	}
}