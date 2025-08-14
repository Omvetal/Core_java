interface Bank
{
	void deposit(int amount) throws InvalidAmountException;
	double withdraw(int amount) throws InvalidAmountException, InsufficientFundException;
	void balanceInquiry();
	
}
class SbiBank implements Bank
{
	public double balance;
	SbiBank(double balance)
	{
		this.balance = balance;
	}
	public void deposit(int amount) throws InvalidAmountException
	{
		if(amount<0)
		{
			throw new InvalidAmountException("Ammount should be Positive value");
		}
		else
		{
			this.balance = balance + amount;
		}
	}
	public double withdraw(int amount) throws InvalidAmountException, InsufficientFundException
	{
		if(amount<0)
		{
			throw new InvalidAmountException("Ammount should be Positive value");
		}
		this.balance = balance + amount;
		
		if(this.balance<amount)
		{
			throw new InsufficientFundException("Insufficient Bank balance");
		}
		this.balance = balance - amount;
		return balance;
	}
	public void balanceInquiry()
	{
		System.out.println("Acount balance : "+this.balance);
	}
}
class InvalidAmountException extends Exception
{
	InvalidAmountException(String s)
	{
		super(s);
	}
	InvalidAmountException()
	{
		
	}
}
class InsufficientFundException extends Exception
{
	InsufficientFundException(String s)
	{
		super(s);
	}
	InsufficientFundException()
	{
		
	}
}
class Customer
{
	public static void main(String args[])
	{
		SbiBank sbnk = new SbiBank(50000);
		try
		{
			sbnk.deposit(-30000);
		}
		catch(InvalidAmountException iae)
		{
			iae.printStackTrace();
		}
	}	
}