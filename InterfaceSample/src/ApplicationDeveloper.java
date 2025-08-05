
public class ApplicationDeveloper implements InterfaceAPI {
	public void onText(String data) {
		System.out.println(data);
	}
	
	ApplicationDeveloper(){
		TextScanner ts=new TextScanner(this);
		ts.scan();
	}
	

	public static void main(String a[]) {
		ApplicationDeveloper ap=new ApplicationDeveloper();
	}
}
