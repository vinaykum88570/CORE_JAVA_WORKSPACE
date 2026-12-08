package dec2026;

public class ArrayDemo {

	public static void main(String[] args) {
		int[] a= new int[5];
		a[0]=10;
		a[1]=20;
		a[2]=13;
		a[3]=14;
		a[4]=15;
		
		int total=0;
		for(int c: a) {
			total=total+c;
		}
		System.out.println(total);
		
//		for(int i=0;i<a.length;i++) {
//			System.out.println(a[i]);
//		}
		
//		int i=0;
//		while(i<a.length) {
//			System.out.println(a[i]);
//			i++;
//		}
	}

}
