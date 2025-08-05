package multiplicationtableJava;
import java.util.Scanner;
public class MultiplySample {
public static void main(String ar[]) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int key=sc.nextInt();
	for(int i=0;i<=10;i++) {
		System.out.println("\t"+i+" X "+key+" = "+i*key);
	}
}
}
