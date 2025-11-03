package com.assignment2;

public class CLAQ5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float num1 = Float.parseFloat(args[0]);
		float num2 = Float.parseFloat(args[1]);
		float num3 = Float.parseFloat(args[2]);
		boolean res=((num1<num2)&&(num2<num3))||((num1>num2)&&(num2>num3));
		System.out.println("Strict Order Check "+args[0]+" " +args[1]+" "+
		args[2]+" ----> "+ res);
	}

}
