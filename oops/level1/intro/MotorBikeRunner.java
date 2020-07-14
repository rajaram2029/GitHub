package oops.level1.intro;

import java.util.Scanner;

public class MotorBikeRunner {

	public static void main(String[] args) {

		MotorBike Ducati=new MotorBike();
		MotorBike Honda=new MotorBike();
		
		Ducati.start();
		System.out.println("Enter Ducati Speed\n");
		Scanner num =new Scanner(System.in);
		int a=num.nextInt();
		System.out.println("Ducati speed is"+a);
		Honda.start();
		System.out.println("Enter Honda Speed\n");
		Scanner n1 =new Scanner(System.in);
		int b=n1.nextInt();
		System.out.println("Honda speed is"+b);
	
	
	}

}
			