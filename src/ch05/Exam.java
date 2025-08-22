package ch05;

import java.util.Scanner;

public class Exam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*책 > 126페이지 2번 문제*/
		Scanner sc = new Scanner(System.in);
		
		int intArray[] = new int[10];
		System.out.println("정수 10개를 입력하세요.");
		for(int i=0; i<intArray.length; i++) {
			intArray[i]=sc.nextInt();
		}
		for(int j=0; j<intArray.length; j++) {
			if(intArray[j] % 3==0) {
				System.out.println(intArray[j]);
			}
		}
	}

}
