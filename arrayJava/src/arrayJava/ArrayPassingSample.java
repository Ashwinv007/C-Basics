package arrayJava;
import java.util.Scanner;
public class ArrayPassingSample {
	static Scanner suresh=new Scanner(System.in);
	public static void main(String ar[]) {
		System.out.println("Enter array size: ");
		int arraySize=suresh.nextInt();
		int[] values= new int[100];
		getArray(values,arraySize);
		displayArray(values,arraySize);
	}
	static void getArray(int[] array,int length) {
		System.out.println("Enter array Values: \n");
		for(int i=0;i<length;i++) {
	       array[i]=suresh.nextInt();
		}
	}
static void displayArray(int[] array,int length) {
	System.out.println("Array values are: \n");
	for(int i=0;i<length;i++) {
		System.out.println("\t"+array[i]);
	}
}
}
