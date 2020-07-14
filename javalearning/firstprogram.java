package javalearning;
import java.util.Scanner;

public class firstprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		System.out.print("Enter number");
		Scanner num =new Scanner(System.in);
		a=num.nextInt();
		switch(a) {
		case 0:
			System.out.print("Entered number is"+a);
		break;
		
		case 1:
			System.out.print("Entered number is"+a);
		break;
			
		case 2:
			int b=a+4;
			System.out.print("Entered number is"+b);
		break;
		
		case 3:
			System.out.print("Entered number is"+a);
		break;
		
		case 4:
			System.out.print("Entered number is"+a);
		break;
		
		default:
			System.out.print("Entered number is greater than 4");
		
		}
	}
}
