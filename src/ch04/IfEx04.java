package ch04;

import java.util.Scanner;

public class IfEx04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("국어 점수를 입력하세요.");
		int kor = sc.nextInt();
		System.out.println("영어 점수를 입력하세요");
		int eng = sc.nextInt();
		int avg = (kor+eng) / 2;
		String srt = (avg>=70 && kor>=60 && eng>=60)?"합격":"불합격";
		String ch="공백";
		
		if(avg>=70 && kor>=60 && eng>=60) {
			if(avg>=90) {
				ch="1등급입니다.";
			}else if(avg>=80 && avg<90) {
				ch="2등급입니다.";
			}else if(avg>=70 && avg<80) {
				ch="3등급입니다.";
			}
			System.out.println("합격여부 : "+srt);
			System.out.println("평균점수 : "+avg);
			System.out.println("등급 : "+ ch);
		}else {
			System.out.println("불합격입니다.");
		}
	}

}
