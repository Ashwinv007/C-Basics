package numberPatternPrintingJava;
import java.util.Scanner;
public class StarSample {
	public static void main(String ar[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number=sc.nextInt();
		for(int i=1;i<=number;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*\t");
			}
			System.out.println("\n");
		}
	}

}
