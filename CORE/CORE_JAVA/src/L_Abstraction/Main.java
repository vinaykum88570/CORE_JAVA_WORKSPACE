package L_Abstraction;

abstract class Animal{
	abstract void sound();
	
	void sleep() {
		System.out.println("Animal is sleeping");
	}
	
}

class Main extends Animal{

	@Override
	void sound() {
		System.out.println("Dog Barks");
	}
	public static void main(String[] args) {
		
		Animal animal = new Main();
		animal.sleep();;

	}
	
}

