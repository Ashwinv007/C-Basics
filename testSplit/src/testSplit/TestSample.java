package testSplit;

import java.util.Arrays;

public class TestSample {
	public static void main(String ar[]) {
//		String value="1+23-2*56/3456";
//		int len=value.length();
//		System.out.println(len);
//		 String result=value.split("(?<=[-+*/])|(?=[-+*/])")[len-6];
//		 
//		 System.out.println(result);
//		 
	
	
	
		 String equation = "1.5+4.2*56";

		 String regex = "(?<=op)|(?=op)".replace("op", "[-+*/()]");
 		 String[] eq=equation.split("\\\\s*(?=[+\\\\-*/])|(?<=[+\\\\-*/])\\\\s*");

		 // actual regex becomes (?<=[-+*/()])|(?=[-+*/()])
// equation.split(regex);
//System.out.println();
		 
	
		 String res=Arrays.toString(equation.split(regex));
		 String result = res.substring(res.length() - 2);

	 System.out.println(Arrays.toString(eq));
	}
	
	
	
	

}
