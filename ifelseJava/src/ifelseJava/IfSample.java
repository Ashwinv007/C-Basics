package ifelseJava;
import java.util.Scanner;
public class IfSample {
	public static void main(String a[]) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int inputKey=s.nextInt();
		if(inputKey<0) {
			System.out.println(inputKey+" is negative.");
			
		}else {
			System.out.println(inputKey+" is positive.");
		}
	}
	

}
