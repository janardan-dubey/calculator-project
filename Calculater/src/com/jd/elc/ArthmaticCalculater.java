package com.jd.elc;

import com.jd.blc.Calculater;

public class ArthmaticCalculater 
{
  void main ()
	{
		int num1 = Integer.parseInt(IO.readln("Enter first number: "));
		int num2 = Integer.parseInt(IO.readln("Enter second number: "));
		
		IO.println("Addition of two no is "+Calculater.add(num1, num2));

		IO.println("Subtraction of two no is "+Calculater.sub(num1, num2));
		
		IO.println("Multiplication of two no is " +Calculater.mul(num1, num2));

		IO.println("Division of two no is "+Calculater.div(num1, num2));
	}
}
