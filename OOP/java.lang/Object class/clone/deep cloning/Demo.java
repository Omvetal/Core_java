class Address implements Cloneable
{
	int lane_no, house_no;
	String area;
	
	Address(int lane_no,int house_no,String area)
	{
		this.lane_no = lane_no;
		this.house_no = house_no;
		this.area = area;
	}
	
	public String toString()
	{
		return this.lane_no + " " + this.house_no + " " + this.area;
	}
	public Object clone()throws CloneNotSupportedException 
	{
		return super.clone();
	}
}
class Student implements Cloneable
{
	int roll_no;
	String name;
	Address add;
	Student(int roll_no,String name,Address add)
	{
		this.roll_no = roll_no;
		this.name = name;
		this.add = add;
	}
	public String toString()
	{
		return this.roll_no + " " + this.name + " " + add.toString();
	}
	public Object clone()throws CloneNotSupportedException 
	{
		Student s = (Student) super.clone();
		s.add = (Address) add.clone();
		return s;
	}
}
class Demo
{
	public static void main(String args[]) throws CloneNotSupportedException 
	{
		Student s1 = new Student(001,"Om",new Address(123,205,"Aurangabad"));
		System.out.println(s1);
		Student s2 = (Student) s1.clone();
		System.out.println(s2);
		s1.roll_no = 005;
		s2.name = "Shiv";
		s1.add.house_no = 305;              //shalow cloning 
		System.out.println(s1);
		System.out.println(s2);
	}
}