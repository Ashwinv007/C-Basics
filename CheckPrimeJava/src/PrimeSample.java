import java.util.Scanner;
public class PrimeSample {
public static void main(String ar[]) {
	Scanner pro=new Scanner(System.in);
	System.out.println("Enter a number: ");
	int key=pro.nextInt();
	int flag=0;
	for(int i=2;i<=key/2;i++) {
		if(key%i==0) {
			 flag =1;
			break;
		}
	}
if(flag==0) {
	System.out.println(key+" is a Prime Number.");
}else {
	System.out.println(key+" is NOT a Prime number. ");
}
}

}
