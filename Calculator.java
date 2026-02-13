package Calculator;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		
		
		int x,y,result;
		Scanner sc = new Scanner(System.in);
		
		while(true) {
		 System.out.println("1.Sum");
		 System.out.println("2.Subtraction ");
		 System.out.println("3.Multiplication");
		 System.out.println("4.Division ");
		 System.out.println("Choose your option  = ");
		 int ch =sc.nextInt();
		 
		  switch(ch) {
		  case 1:
			  System.out.println("Enter number1 =  ");
				 x= sc.nextInt();
				 System.out.println("Enter  number2 =  ");
				 y= sc.nextInt();
				  result=x+y;
				 System.out.println("Sum = "+result);
				 System.out.println();
			  break;
		  case 2:
			  System.out.println("Enter number1 =  ");
				 x= sc.nextInt();
				 System.out.println("Enter  number2 =  ");
				 y= sc.nextInt();
				  result=x-y;
				 System.out.println("Subtraction = "+result);
				 System.out.println();
			  break;
		  case 3:
			  System.out.println("Enter number1 =  ");
				 x= sc.nextInt();
				 System.out.println("Enter  number2 =  ");
				 y= sc.nextInt();
				 result=x*y;
				 System.out.println("Multiplication = "+result);
				 System.out.println();
			  break;
		  case 4:
			  System.out.println("Enter number1 =  ");
				double x1= sc.nextDouble();
				 System.out.println("Enter  number2 =  ");
				double y1= sc.nextDouble();
				double  result1=x1/y1;
				 System.out.println("Division = "+result1);
				 System.out.println();
			  break;
			  default:
				  System.out.println("wrong choice");
				  
			  
		  }
		 
		 }
		
	}

}

