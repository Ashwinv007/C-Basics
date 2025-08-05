package breakandContinueJava;
import java.util.Scanner;
public class SampleBreakandContinue {
public static void main(String ar[]) {
	Scanner bro=new Scanner(System.in);
	System.out.println("Enter a limit: ");
	int limit=bro.nextInt();
	for(int i=0;i<limit;i++) {
		System.out.println("Ashwin \n");
		if(i==5) {
			continue;
		}
		System.out.println("V \n");
	}
	System.out.println("Upcoming trillianare and Film celebrity");
}
}
