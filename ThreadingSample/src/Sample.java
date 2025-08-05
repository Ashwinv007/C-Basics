
public class Sample {
	public static void main(String a[]) {
		SampleThread st1=new SampleThread(1);
		SampleThread st2=new SampleThread(2);
		SampleThread st3=new SampleThread(3);
		
		Thread th=new Thread(st1);
	Thread t=new Thread(st2);
	Thread tr=new Thread(st3);
		th.start();
		t.start();
		tr.start();
		}
}
