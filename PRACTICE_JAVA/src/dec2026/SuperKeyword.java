package dec2026;

class SuperDemo{
	
	int x= 10;
	
}
public class SuperKeyword extends SuperDemo {
    int x=20;
 
    public void demo() {
    	System.out.println(super.x);
    }
    
	public static void main(String[] args) {
		SuperKeyword s = new SuperKeyword();
       s.demo();
	}

}
