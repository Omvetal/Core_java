class Client
{
	private int id, age, salary;
	public int getId()
	{
		return this.id;
	}
	public void setId(int id)
	{
		this.age = age;
	}
	public int getAge()
	{
		return this.age;
	}
	public void setAge(int age)
	{
		this.age = age;
	}
	public int getSalary()
	{
		return this.salary;
	}
	public void setSalary(int salary)
	{
		this.salary = salary;
	}
}
class Server
{
	public static void main(String args[])
	{
		Client ref = new Client();
		ref.setId(007);
		ref.setAge(27);
		ref.setSalary(5400000);
		System.out.println(ref.getId());
		System.out.println(ref.getAge());
		System.out.println(ref.getSalary());
	}
}