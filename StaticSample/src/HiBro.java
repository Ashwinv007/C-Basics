
public class HiBro {
int a;
static int b=20;
public static void main(String ar[]) {
	HiBro obj1=new HiBro();
	System.out.println("");
//	System.out.println(obj1.b);
	HiBro obj2=new HiBro();
obj1.a=100;
System.out.println(obj2.a);
obj1.hello();
}

 void hello() {
	System.out.println("Hi");
	}
}
