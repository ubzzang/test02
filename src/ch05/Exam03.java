package ch05;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String eng[] = {"student","love","java","happy","future"};
		String kor[] = {"학생","사랑","자바","행복한","미래"};
		
		while(true) {
			System.out.println("영어 단어를 입력하세요.");
			Scanner sc = new Scanner(System.in);
			String word = sc.next();
			if(word.equals("exit")) {
				break;
			}
			int index=-1;
			for(int i=0; i<eng.length; i++) {
				if(word.equals(eng[i])){
					index = i;
					break;
				}
			}
			System.out.println(kor[index]);
		}
		System.out.println("종료합니다.");
	}

}
