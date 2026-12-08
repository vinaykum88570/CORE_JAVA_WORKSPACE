package dec2026;


abstract class AbstractD{
	
	abstract void show();
	void print() {
		System.out.println("print () method");
	}
}
public class AbstractionDemo extends AbstractD {

	public static void main(String[] args) {
		
		AbstractionDemo d = new AbstractionDemo();
		d.show();
	}

	@Override
	void show() {
		System.out.println("show () method");
	}
}
