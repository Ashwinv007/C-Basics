package multiDimensionalarrayJava;
import java.util.Scanner;
public class Multi {
	public static void main(String ar[]) {
		Scanner sudhershan=new Scanner(System.in);
		System.out.println("Enter array row length: ");
		int rowLength=sudhershan.nextInt();
		System.out.println("Enter array col length: ");
		int colLength = sudhershan.nextInt();
		int[][] values=new int[100][100];
		System.out.println("Enter array values \n");
		for(int i=0;i<rowLength;i++) {
			for(int j=0;j<colLength;j++) {
				values[i][j]=sudhershan.nextInt();
			}
		}
		System.out.println("Enter array values are: \n");
		for(int i=0;i<rowLength;i++) {
			for(int j=0;j<colLength;j++) {
				System.out.print(values[i][j]+"\t");
			}
			System.out.println("\n");
		}
		
	}

}
