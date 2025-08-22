package ch04;

import java.util.Scanner;

public class CaseEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("첫번쨰 숫자를 입력하세요.");
		int num1 = sc.nextInt();
		System.out.println("두번째 숫자를 입력하세요.");
		int num2 = sc.nextInt();
		System.out.println("연산자를 입력하세요.");
		String oper = sc.next();
		
		switch(oper){
			case "+" :
				System.out.println(num1+num2);
				break;
			case "-" :
				System.out.println(num1-num2);
				break;
			case "*" :
				System.out.println(num1*num2);
				break;
			case "/" :
				System.out.println(num1/num2);
				break;
			case "%" :
				System.out.println(num1%num2);
				break;
		}
	}

}
