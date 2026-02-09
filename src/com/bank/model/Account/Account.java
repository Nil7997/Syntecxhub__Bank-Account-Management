package com.bank.model.Account;

public class Account
{
	private int AccNo;
	private  String AccNm;
	private String Addr;
	private String PanNo;
	private int AadharNo;
	private long MobNo;
	private double CurrentBal;
	
	public int getAccNo() {
		return AccNo;
	}
	public void setAccNo(int accNo) {
		AccNo = accNo;
	}
	public String getAccNm() {
		return AccNm;
	}
	public void setAccNm(String accNm) {
		AccNm = accNm;
	}
	public String getAddr() {
		return Addr;
	}
	public void setAddr(String addr) {
		Addr = addr;
	}
	public String getPanNo() {
		return PanNo;
	}
	public void setPanNo(String panNo) {
		PanNo = panNo;
	}
	public int getAadharNo() {
		return AadharNo;
	}
	public void setAadharNo(int aadharNo) {
		AadharNo = aadharNo;
	}
	public long getMobNo() {
		return MobNo;
	}
	public void setMobNo(long mobNo) {
		MobNo = mobNo;
	}
	public double getCurrentBal() {
		return CurrentBal;
	}
	public void setCurrentBal(double newbalance) {
		CurrentBal = newbalance;
	}
	
	

}
