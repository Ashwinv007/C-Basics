package selectionsortJava;
import java.util.Scanner;
public class Dample {
	public static void main(String ar[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array limit: ");
		int[] values=new int[100];
		int limit=sc.nextInt();
		System.out.println("Enter array values: ");
		for(int i=0;i<limit;i++) {
			values[i]=sc.nextInt();
		}
		for(int i=0;i<limit-1;i++) {
			for(int j=i+1;j<limit;j++) {
				if(values[i]>values[j]) {
					int temp=values[i];
					values[i]=values[j];
					values[j]=temp;
				}
			}
		}
		System.out.println("Sorted array values are: \n");
		for(int i=0;i<limit;i++) {
			System.out.print(values[i]+"\t");
		}
	}

}
