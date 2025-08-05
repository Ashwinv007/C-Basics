
public class TextScanner {
Hello obj;

public TextScanner(Hello obj){
	this.obj=obj;
}

void scan() {
	String result="Hello World!";
	obj.onText(result);
}
}
