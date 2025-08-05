package simpleInterestJava;
import java.util.Scanner;
public class Sample {
	public static void main(String ar[]) {
		Scanner bhai=new Scanner(System.in);
		System.out.println("Enter Principal amount: ");
		int PA=bhai.nextInt();
		System.out.println("Enter Interest rate: ");
		int I=bhai.nextInt();
		System.out.println("Enter Number of Years: ");
		float Years=bhai.nextFloat();
		
		float result= (PA*I*Years)/100;
		System.out.println("Simple Interest is: "+result);
	}

}
