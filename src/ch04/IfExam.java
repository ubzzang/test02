package ch04;

import java.util.Scanner;

public class IfExam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("커피를 주문하세요>>");
		String coffee = sc.next();
		int num = sc.nextInt();
		int price=0;
		
//		if(coffee == "에스프레소") {
//			System.out.println(2000*num+"웝 입니다.");
//		}else if(coffee=="아메리카노") {
//			System.out.println(2500*num+"웝 입니다.");
//		}else if(coffee=="카푸치노") {
//			System.out.println(3000*num+"웝 입니다.");
//		}else if(coffee=="카페라떼") {
//			System.out.println(3500*num+"웝 입니다.");
//		}else {
//			System.out.println("잘못입력하셨습니다.");
//		}
		
		switch(coffee) {
		case "에스프레소":
			price=2000;
		case "아메리카노":
			price=2500;
			break;
		case "카푸치노":
			price=3000;
			break;
		case "카페라떼":
			price=3500;
			break;
		}
		System.out.println("가격은"+price*num+"입니다.");
	}

}
