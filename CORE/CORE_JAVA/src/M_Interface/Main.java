package M_Interface;

interface A{
	//Abstract Methods
	void print();
	
	// Default methods
	default void show() {
		 System.out.println("Default Method");
	}
	
	static void display() {
	    System.out.println("Static Method");
	}
}
class B implements A{

	@Override
	public void print() {
		   System.out.println("Hello Java");
	}
}
class Main{
	
	public static void main(String[] args) {
		 B obj = new B();
		 obj.print();
		 obj.show();
		 A.display();
	}
}