package com.jd.blc;

public class Calculater 
{
	public static int add (int num1, int num2)
	{
		int addition = num1 + num2;
		return addition;
	}
	
	public static int sub (int num1, int num2)
	{
		int subtraction = num1 - num2;
		return subtraction;
	}
	
	public static int mul (int num1, int num2)
	{
		int multiplication = num1 * num2;
		return multiplication;
	}
	
	public static int div (int num1, int num2)
	{
		if (num2 == 0)
		{
			System.out.println("Numbers cannot be divided by zero...");
			return 0;
		}
		
		int division = num1 / num2;
		return division;
	}
}
