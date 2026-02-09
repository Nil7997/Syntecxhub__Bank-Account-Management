
package com.bank.ServiceImple;

import java.util.Scanner;

import com.bank.ServiceProvider.RBI;
import com.bank.model.Account.Account;

public class COSMOS implements RBI
{
	Account a = null;
	Scanner sc = new Scanner(System.in);
	@Override
	public void createAcc() {
		a = new Account();
		System.out.println("Enter your name:");
		String name = sc.next() + sc.nextLine();
		a.setAccNm(name);
		
		   
	

		System.out.println("Enter Account number:");
		int accno = sc.nextInt();
		a.setAccNo(accno);

		System.out.println("Enter your address:");
		String addr = sc.next();
		a.setAddr(addr);

		System.out.println("Enter your PAN Number:");
		String pan = sc.next();
		a.setPanNo(pan);

		System.out.println("Enter your Aadhar Number:");
		int aadhar = sc.nextInt();
		a.setAadharNo(aadhar);

		System.out.println("Enter your Mobile Number:");
		long mob = sc.nextLong();
		a.setMobNo(mob);

		System.out.println("Enter your Current Balance:");
		float bal = sc.nextFloat();
		a.setCurrentBal(bal);

		System.out.println("\n");
		System.out.println("Account created successfully!!!!!!");
		System.out.println("****************************************************** ");
		System.err.println(" \n");

		
	}
	@Override
	public void viewAcc() {
		// TODO Auto-generated method stub
		if (a != null)
			{
				System.out.println(" ");
				System.out.println("Your account details are:- ");
				System.out.println(" ");
				System.out.println("Acc Name.    :" + a.getAccNm());
				System.out.println("Acc No.      :" + a.getAccNo());
				System.out.println("Adddess      :" + a.getAddr());
				System.out.println("Pan No.      :" + a.getPanNo());
				System.out.println("Aadhar No.   :" + a.getAadharNo());
				System.out.println("Mobile No.   :" + a.getMobNo());
				System.out.println("Balance      :" + a.getCurrentBal());
				System.out.println("*************************************************** ");
				System.out.println("\n");
	
			} else 
			{
				System.out.println("You dont have any Account yet...."+"\n	Please create Account first..");
				System.out.println("************************************************ ");
	
			}		
	}
	@Override
	public void depositeMoney() {
		// TODO Auto-generated method stub

		if (a != null) 
		{
			double balance = a.getCurrentBal();
			System.out.println("Enter amount you want to demposite:");
			int deposit = sc.nextInt();

			if (deposit >= 100 && deposit <= 100000) {
				double newbalance = balance + deposit;
				a.setCurrentBal(newbalance);
				System.out.println("Amount  deposited sucessfully...");
				System.out.println("************************************************ ");
				System.out.println(" ");
			} else 
			{
				System.out.println("You can deposite 100 to 100000 range only");
				System.out.println("************************************************ ");
				System.err.println(" ");
			}

		} else 
		{
			System.out.println("You dont hv any account to deposite money ...");
			System.out.println("Please create account first:");
			System.out.println("press 1 to create acc. ");
			System.out.println("************************************************ ");
			System.err.println(" ");

		}


	}
	@Override
	public void withdrowlMoney() {
		// TODO Auto-generated method stub
	    System.out.println("Withdrawl Money Counter");

	    if (a != null)
	    {
	        double avbal = a.getCurrentBal();

	        System.out.println("Enter Amount to Withdraw : ");
	        int wm = sc.nextInt();

	        if (wm >= 100 && wm <= 100000)
	        {

	            if (wm <= avbal) 
	            {
	                a.setCurrentBal(avbal - wm);

	                System.out.println("==============================================");
	                System.out.println("Amount withdrawn successfully.");
	                System.out.println("Remaining Balance : " + a.getCurrentBal());
	                System.out.println("==============================================");

	            }
	            else 
	            {
	                System.out.println("==============================================");
	                System.out.println("Insufficient Balance. you can not Withdraw this amout....");
	                System.out.println("Available Balance : " + avbal);
	                System.out.println("==============================================");
	            }

	        } 
	        else 
	        {
	            System.out.println("Please enter amount between 100 to 100000");
	        }
	    } 
	    else 
	    {
	        System.out.println("Please create account first.");
	    }
	
		
	}
	@Override
	public void CheckBal() {
		// TODO Auto-generated method stub

		if (a == null) {
		System.out.println("you dont  any account exist...");
		System.out.println("please create account first..");
		System.out.println("************************************************ ");
	} else 
	{
		System.out.println("your current balnce is:" + a.getCurrentBal());
		System.out.println("************************************************");
		System.out.println("");
	}

	}
	@Override
	public void UpdateMobNo() {
		// TODO Auto-generated method stub

	
		
		
		if (a == null) {
			System.out.println();
			System.out.println("create account first to update mobile no.");
			System.out.println("************************************************");
			System.out.println();
		} else
		{

			System.out.println("previous mob no:-" + a.getMobNo());
			System.out.println("enter new mob no:");
			long mob = sc.nextLong();
			a.setMobNo(mob);
			System.out.println("your new mob no is:" + a.getMobNo());
			System.out.println();
			System.out.println("Mobile number updated sucessfully.....");
			System.out.println("************************************************");
			System.out.println("");
		}

	}
	@Override
	public void updateAddr() {
		// TODO Auto-generated method stub

		if (a == null) 
		{
			System.out.println();
			System.out.println("create account first to updae address .");
			System.out.println("************************************************");
			System.out.println();

		} else
		{

			System.out.println("preious address is:" + a.getAddr());
			System.out.println("enter updated address:");
			String add = sc.next();
			a.setAddr(add);

			System.out.println("your new address is:" + a.getAddr());
			System.out.println();
			System.out.println("Address update successfully----");
			System.out.println("************************************************");
			System.out.println("");

		}

	}
	@Override
	public void updateName() {
		// TODO Auto-generated method stub

		if (a == null) 
		{
			System.out.println("create account first to update name");
			System.out.println("************************************************");
			System.out.println("");
		} 
		else
		{
			System.out.println("previous name:" + a.getAccNm());
			System.out.println("updated name:");
			String name = sc.next();
			a.setAccNm(name);
			System.out.println("updated nameis-:  " + a.getAccNm());
			System.out.println();
			System.out.println("Name update successfully----");
			System.out.println("************************************************");
			System.out.println("");
		}
	}

	}

	
	
	
//-----------------------------------------------------------------------------------------------------------------------------//
