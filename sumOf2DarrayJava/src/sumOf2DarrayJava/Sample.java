package sumOf2DarrayJava;
import java.util.Scanner;
public class Sample {
	public static void main(String ar[]) {
		int i,j;
		int[][] values1=new int[100][100];
		int[][] values2=new int[100][100];
		int[][] sum= new int[100][100];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array Row Length: ");
		int rowLength=sc.nextInt();
		System.out.println("Enter array coloumn Length: ");
		int colLength=sc.nextInt();
		System.out.println("Enter array1 values: ");
		for(i=0;i<rowLength;i++) {
			for(j=0;j<colLength;j++) {
				values1[i][j]=sc.nextInt();
			}
		}
		System.out.println("Enter array 2 values: ");
		for(i=0;i<rowLength;i++) {
			for(j=0;j<colLength;j++) {
				values2[i][j]=sc.nextInt();
			}
		}
		for(i=0;i<rowLength;i++) {
			for(j=0;j<colLength;j++) {
				sum[i][j]=(values1[i][j]+values2[i][j]);
			}
			
		}
		
		System.out.println("Summ of Array is: \n");
		for(i=0;i<rowLength;i++) {
			for(j=0;j<colLength;j++) {
				System.out.print(sum[i][j]+"\t");
			}
			System.out.println("\n");
		}
	}

}
