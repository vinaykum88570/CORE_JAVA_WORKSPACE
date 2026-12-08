package dec2026;

class DemoStatic {
	public static void demostatic() {
		System.out.println("demostatic methods");
	}
}
public class StaticMethod {

	public static void staticdemo() {
		System.out.println("staticdemo methods");
	}
	
	public static void main(String[] args) {
		
		staticdemo();
		DemoStatic.demostatic();
	}
}

