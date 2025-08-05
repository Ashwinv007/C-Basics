package averageJava;
import java.util.Scanner;
public class AverageSample {
	public static void main(String ar[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		int average=(num1+num2+num3)/3;
		System.out.println("Average is: "+average);
	}

}
