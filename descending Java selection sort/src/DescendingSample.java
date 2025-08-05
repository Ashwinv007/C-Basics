import java.util.Scanner;
public class DescendingSample {
public static void main(String ar[]) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a limit: ");
	int limit=sc.nextInt();
	int[] values = new int[100];
	System.out.println("Enter the array values: \n");
	for(int i=0;i<limit;i++) {
		values[i]=sc.nextInt();
	}
	
 for(int i=0;i<limit-1;i++) {
	 for(int j=i+1;j<limit;j++) {
		 if(values[i]<values[j]) {
			 int temp=values[i];
			 values[i]=values[j];
			 values[j]=temp;
		 }
	 }
 }
 System.out.println("Sorted Array: \n");
 for(int i=0;i<limit;i++) {
	 System.out.println(values[i]+"\t");
 }
}
}
