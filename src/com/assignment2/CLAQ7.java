package com.assignment2;

public class CLAQ7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int min=1;
		int max=6;
		int firstDie=1+(int) ((max-min+1)*Math.random());
		int secondDie=1+(int) ((max-min+1)*Math.random());
		int sum=firstDie+secondDie;
		System.out.println("First Die "+firstDie);
		System.out.println("Second Die "+secondDie);
		System.out.println("Sum "+sum);

	}

}
