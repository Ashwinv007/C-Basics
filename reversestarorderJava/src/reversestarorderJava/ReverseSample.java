package reversestarorderJava;
import java.util.Scanner;
public class ReverseSample {
	public static void main(String ar[]) {
		Scanner star=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number=star.nextInt();
		for(int i=number;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*\t");
			}
			System.out.println("\n");
		}
	}

}
