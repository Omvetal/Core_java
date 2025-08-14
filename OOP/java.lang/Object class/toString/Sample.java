class Student
{
	private int roll_no;
	private String name, address;
	Student(int roll_no, String name, String address)
	{
		this.roll_no = roll_no;
		this.name = name;
		this.address = address;
	}
	public int getRoll_no()
	{
		return this.roll_no;
	}
	public void setRoll_no(int roll_no)
	{
		this.roll_no = roll_no;
	}
	public String getName()
	{
		return this.name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public String getAddress()
	{
		return this.address;
	}
	public void setAddress(String address)
	{
		this.address = address;
	}
	public String toString()
	{
		return this.roll_no + " " + this.name + " " + this.address;
	}
}
class Sample
{
	public static void main(String args[])
	{
		Student om = new Student(001,"Om","Mumbai");
		System.out.println(om);
	}
}