package arithematicOperations;
import java.util.Scanner;
public class Hello {
	public static void main(String a[]) {
		Scanner sc=new Scanner(System.in);
		Sample obj=new Sample();
		
		System.out.println("Enter 2 numbers: ");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		System.out.println("Enter your choice: \n1 for Addition \n2 for Subtraction \n3 for Multiplication \n4 for Division");
		int choice=sc.nextInt();
		switch(choice) {
		case 1: obj.addition(num1,num2);
		break;
		case 2: obj.subtraction(num1,num2);
		break;
		case 3: obj.multiplication(num1,num2);
		break;
		case 4: obj.division(num1,num2);
		}
		
	}

}
