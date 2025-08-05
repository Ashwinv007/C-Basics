package gradeJava;
import java.util.Scanner;
public class GradeSample {
	public static void main(String ar[]) {
		Scanner sudhakaran=new Scanner(System.in);
		System.out.println("Enter your mark percentage: ");
		int markPercentage=sudhakaran.nextInt();
		if(markPercentage<50) {
			System.out.println("Failed");
		}else if(markPercentage>=50 && markPercentage<=59) {
			System.out.println("E");
		}else if(markPercentage>=60 && markPercentage<=69) {
			System.out.println("D");
		}else if(markPercentage>=70 && markPercentage<=79) {
			System.out.println("C");
		}else if(markPercentage>=80 && markPercentage<=89) {
			System.out.println("B");
		}else if(markPercentage>=90 && markPercentage<=100) {
			System.out.println("A");
		}else {
			System.out.println("Please enter your correct mark Percentage.");
		}
	}

}
