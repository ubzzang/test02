package ch05;

public class Exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*책 > 126페이지 2번 문제 응용문제*/
		int iArray[] = new int[10];
		
		System.out.println("랜덤함수를 사용해서 난수 10개 생성하여 3의 배수 나타내기");
		for(int i=0; i<iArray.length; i++) {
			int num=(int)(Math.random()*20)+1;
			boolean flag=false;
			
			for(int j=0; j<i; j++) {
				if(iArray[j]==num) {
					flag=true;
					break;
				}
			}
			if(flag==true) {
				i--;
				continue;
			}
			iArray[i]= num;
			System.out.print("난수는"+iArray[i]+" ");
		}
		
		System.out.println();
		
//		for(int i=0; i<iArray.length; i++) {
//			if(iArray[i] % 3==0) {
//				System.out.println("3의배수"+iArray[i]);
//			}
//		}
		
		/*forEach 문으로 바꾸기*/
		for(int n:iArray) {
			if(n%3==0) {
				System.out.println(n);
			}
		}
	}

}
