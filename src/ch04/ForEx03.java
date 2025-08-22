package ch04;

public class ForEx03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*문제1*/
		for(int i=10;i>=5;i++) {
			for(int j=i;j>=(i-5); j--) {
				System.out.print(j+"\t");
			}
		System.out.println();
		}
		
		System.out.println();
		
		/*문제2*/
		for(int i=1; i<6; i++) {
			for(int j=i; j<6; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println();
		
		/*문제3*/
		for(int i=1; i<6; i++) {
			for(int j=1; i+j<=6;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println();
		
		/*문제4*/
		for(int i=0; i<5; i++) {
			for(int j=-5;j<=5; j++) {
				if(Math.abs(j)<=i) {
					System.out.print("*");
				}else {
					System.out.print("");
				}
			}
			System.out.println();
		}
	}

}
