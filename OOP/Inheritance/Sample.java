class Employee
{
	private int e_id, salary;
	private String e_name, dsg;
	
	public Employee(int e_id,String e_name, int salary, String dsg)
	{
		this.e_id = e_id;
		this.salary = salary;
		this.e_name = e_name;
		this.dsg = dsg;
	}
}
class Manager extends Employee
{
	private int bonus;
	
	public Manager(int e_id,String e_name, int salary, String dsg, int bonus)
	{
		super(e_id,e_name,salary,dsg);
		this.bonus = bonus;
	}
}
class Sample
{
	public static void main(String args[])
	{
		Manager om = new Manager(001,"Om Vetal",500000,"Manager",10000);
	}
}