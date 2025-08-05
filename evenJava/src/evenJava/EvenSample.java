package evenJava;
import java.util.Scanner;
public class EvenSample {
public static void main(String ar[]) {
	Scanner damodharan=new Scanner(System.in);
	System.out.println("Enter a number: ");
	int limit=damodharan.nextInt();
	for(int i=0;i<=limit;i++) {
		if(i%2==0) {
			System.out.println(i+"\n");
		}else {
			System.out.println("odd number");
		}
	}
}
}
