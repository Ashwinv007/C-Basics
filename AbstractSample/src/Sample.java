
public class Sample extends Hello{
	
	void onText(String data) {
		System.out.println(data);
	}
	
Sample(){
	TextScanner ts = new TextScanner(this);
	ts.scan();
	
}

public static void main(String ar[]) {
	Sample s=new Sample();
}
}
