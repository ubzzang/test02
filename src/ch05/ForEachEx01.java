package ch05;

public class ForEachEx01 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*읽기 전용임*/
		int iArray[]= {1,2,3,4,5};
		for(int k:iArray) {
			System.out.println(k);
		}
		
		System.out.println();
		
		int[] num= {1,2,3,4,5};
		int sum=0;
		for(int k:num)
			sum+=k;
		System.out.println("합은"+sum);
		
		System.out.println();
		
		String name[]= {"사과","배","바나나","체리","딸기","포도"};
		for(String s:name)
			System.out.print(s + " ");
		
		
		
		enum Week{월,화,수,목,금,토,일}
		for(Week day:Week.values())
			System.out.println(day+"요일");
	}

}
