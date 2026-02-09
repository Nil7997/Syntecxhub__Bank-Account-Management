package com.bank.BankApp_Main;

import java.util.Scanner;


import com.bank.ServiceImple.COSMOS;
import com.bank.ServiceProvider.RBI;

public class BankApplication
{
	static
	{
		System.out.println("|----------.. Welcome to COSMOS Bank.. ----------------|");
		System.out.println();
	}

	public static void main(String[] args) 
	{
		RBI r = new COSMOS();
		Scanner s = new Scanner(System.in);
		boolean flag = true;

		while (flag) 
		{
			System.out.println("Press 1 to Create Acc:");
			System.out.println("Press 2 to View Acc Details:");
			System.out.println("Press 3 to Deposit Money:");
			System.out.println("Press 4 to Withdrowl Money:");
			System.out.println("Press 5 to Check Balance:");
			System.out.println("Press 6 to Update Address:");
			System.out.println("Press 7 to Update Mobile Number:");
			System.out.println("Press 8 to Update Name:");
			System.out.println("press 9 to exit ");

			int ch = s.nextInt();
			switch (ch) 
			{
			case 1:
				r.createAcc();
				
				break;
			case 2:
				r.viewAcc();
				break;
			case 3:
				r.depositeMoney();
				break;
			case 4:
				r.withdrowlMoney();
				break;
			case 5:
				r.CheckBal();
				break;
			case 6:
				r.updateAddr();
				break;
			case 7:
				r.UpdateMobNo();
				break;
			case 8:
				r.updateName();
				break;
			case 9:
				flag=false;
				System.out.println("Exit............");
				break;

			default:
				System.out.println("You press wrong number.. "+"\n We only have 8 cases to operate...");
				System.out.println("********************************");
				System.out.println();
				break;
			}

		}
		s.close();

	}

}
