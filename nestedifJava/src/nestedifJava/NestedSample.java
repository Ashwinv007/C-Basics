package nestedifJava;
import java.util.Scanner;
public class NestedSample {
	public static void main(String ar[]) {
		Scanner ramesh=new Scanner(System.in);
		System.out.println("Enter 3 numbers: ");
		int number1=ramesh.nextInt();
		int number2=ramesh.nextInt();
		int number3=ramesh.nextInt();
		
		if(number1>number2) {
			if(number1>number3) {
				System.out.println(number1+" is Greatest.");
			}else {
				System.out.println(number3+" is Greatest.");
			}
		}else {
			if(number2>number3) {
				System.out.println(number2+" is Greatest.");
			}else {
				System.out.println(number3+" is Greatest.");
				
			}
		}
	}

}
