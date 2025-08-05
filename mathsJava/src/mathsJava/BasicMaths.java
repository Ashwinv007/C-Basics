package mathsJava;
import java.util.Scanner;
public class BasicMaths {
public static void main(String ar[]) {
	Scanner machine=new Scanner(System.in);
	System.out.println("Enter 2 numbers: \n");
	int num1=machine.nextInt();
	int num2=machine.nextInt();
	System.out.println("|| Enter your choice || \n   1 for Additon\n   2 for Subtraction\n   3 for Multiplication\n   4 for Division");
	int choice=machine.nextInt();
	if(choice==1) {
		System.out.println("Result is: "+(num1+num2));
	}else if(choice==2) {
		System.out.println("Result is: "+(num1-num2));
	}else if(choice==3) {
		System.out.println("Result is: "+(num1*num2));
	}else if(choice==4) {
		System.out.println("Result is: "+(num1/num2));
	}else {
		System.out.println("Please enter numbers from 1-4");
	}
	
}
}
