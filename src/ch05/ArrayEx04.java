package ch05;

public class ArrayEx04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int intArray[] = new int[5];
		int sum=0;
		
		System.out.println("랜덤함수를 사용하여 1~10 사이의 난수 5개를 생성하여 저장");
		for(int i=0; i<intArray.length; i++) {
			int num=(int)(Math.random()*10)+1;
			boolean flag=false;
			
			/* 중복값 없애기 */
			for(int j=0; j<i; j++) {
				if(intArray[j]==num)
					flag=true;
			}
			if(flag) {
				i--;
				continue;
			}
				
			intArray[i]= num;
		}
		
		for(int i=0; i<intArray.length; i++) {
			System.out.println("숫자는 "+intArray[i]+"입니다.");
			sum+=intArray[i];
		}
		
		System.out.println("평균은"+(double)sum/intArray.length);
	}

}
