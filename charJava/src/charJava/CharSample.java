package charJava;
import java.util.Scanner;
public class CharSample {
public static void main(String ar[]) {
	System.out.println("Enter a letter: ");
	Scanner sc=new Scanner(System.in);
char letter=sc.next().charAt(0);
System.out.println("Entered character "+letter);
}
}
