interface Simcard
{
	void calling();
	void sms();
}
class Jio implements Simcard
{
	public void calling()
	{
		System.out.println("Jio sim is used for calling");
	}
	public void sms()
	{
		System.out.println("Jio sim is used for sms");
	}
}
class VI implements Simcard
{
	public void calling()
	{
		System.out.println("VI sim is used for calling");
	}
	public void sms()
	{
		System.out.println("VI sim is used for sms");
	}
}
class Airtel implements Simcard
{
	public void calling()
	{
		System.out.println("Airtel sim is used for calling");
	}
	public void sms()
	{
		System.out.println("Airtel sim is used for sms");
	}
}
class Mobile
{
	void insertSim(Simcard s)
	{
		s.calling();
		s.sms();
	}
}
class MobileUser
{
	public static void main(String args[])
	{
		Mobile apple = new Mobile();
		apple.insertSim(new Jio());
	}
}