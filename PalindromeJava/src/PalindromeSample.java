import java.util.Scanner;
public class PalindromeSample {
public static void main(String ar[]) {
	Scanner pal=new Scanner(System.in);
	System.out.println("Enter a string");
	String word=pal.next();
	int len=word.length();
	int flag=0;
	for(int i=0;i<len/2;i++) {
		if(word.charAt(i)!=word.charAt(len-i-1)) {
			flag=1;
			break;
			
		}
		
	}
	if(flag==1) {
		System.out.println(word+" is NOT a Palindrome.");
	}else {
		System.out.println(word+" is a Palindrome.");
	}
}
}
