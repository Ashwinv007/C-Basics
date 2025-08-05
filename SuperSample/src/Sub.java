
public class Sub extends BaseClass{
	Sub(){
		System.out.println("Hello");
	}
	Sub(int a){
		super(10);
		System.out.println("Seb "+a);
	}
	int a=1300;
	void display() {
		System.out.println("Sub");
	}
	
	void hello() {
		super.display();
		super.a=100;
		int c=a+super.a;
		System.out.println(c);
	}

}
