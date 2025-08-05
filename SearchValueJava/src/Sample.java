import java.util.Scanner;
public class Sample {
	public static void main(String ar[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a limit: ");
		int limit =sc.nextInt();
		System.out.println("Enter array values: ");
		int[] values=new int[100];
		for(int i=0;i<limit;i++) {
			values[i]=sc.nextInt();
		}
		System.out.println("Enter search key: ");
		int searchKey=sc.nextInt();
int flag=0;
		for(int i=0;i<limit;i++) {
			if(values[i]==searchKey) {
				flag=1;
				System.out.println(searchKey+" found at position "+(i+1)+".");
				break;
			}
		}
		if(flag==0) {
			System.out.println("Value not found.");
		}
	}

}
