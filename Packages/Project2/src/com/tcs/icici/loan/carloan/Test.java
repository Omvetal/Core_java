package com.tcs.icici.loan.carloan;
class Test extends com.tcs.icici.loan.homeloan.Demo
{
	void run()
	{
		System.out.println(a);
	}
	public static void main(String args[])
	{
		com.tcs.icici.loan.homeloan.Demo d = new com.tcs.icici.loan.homeloan.Demo();
		d.fun();
		com.tcs.icici.loan.homeloan.Demo.gun();
		
		System.out.println(com.tcs.icici.loan.homeloan.Demo.b);
		Test t = new Test();
		t.run();
		System.out.println(t.a);
	}
}