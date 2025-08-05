
import java.util.Scanner;
public class SampleFunction {
public static void main(String a[]) {
	System.out.println("Enter 2 numbers: \n");
	Scanner sc=new Scanner(System.in);
	int num1=sc.nextInt();
	int num2=sc.nextInt();
	
	int result=sum(num1,num2);
	System.out.println("Result is: "+result);
	
}


static int sum(int a, int b) {
	int result=a+b;
	return result;
	
}
}
