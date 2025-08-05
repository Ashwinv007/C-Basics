
public class TextScanner {
InterfaceAPI obj;

public TextScanner(InterfaceAPI object) {
	this.obj=object;
}

void scan() {
	
	
	
	String result="Scanned Text";
	obj.onText(result);
}
}
