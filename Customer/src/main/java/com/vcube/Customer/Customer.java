package com.vcube.Customer;

public class Customer {
	
	int cid;
	String cname;
	String email;
	long phone;
	String address;
	
	public Customer()
	{
		super();
		System.out.println("no arg customer");
	}
	public Customer(int cid)
	{
		this.cid=cid;
		
	}
	public Customer(int cid,String cname)
	{
		this.cid=cid;
		this.cname=cname;
	}
	public Customer(int cid,String cname,String email)
	{
		this.cid=cid;
		this.cname=cname;
		this.email=email;
	}
	public Customer(int cid,String cname, String email, long phone)
	{
		this.cid=cid;
		this.cname=cname;
		this.email=email;
		this.phone=phone;
	}
	public Customer(int cid,String cname,String email,long phone,String address)

	{
		this.cid=cid;
		this.cname=cname;
		this.email=email;
		this.phone=phone;
		this.address=address;
	}
	

}
