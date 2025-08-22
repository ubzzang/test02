package ch05;

public class ArrayEx08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/**
		다음과 같음 5명의 학생의 성적을 저장할 2차원 배열을 작성한다.
		int scroe[][]  
		**/
		int score[][]=new int[5][];
		for(int i=0; i<score.length; i++) {
			int sum=0;
			for(int j=0; j<3; j++) {
				score[i][j]=(int)(Math.random()*50)+50;
				sum+=score[i][j];
			}
			score[i][3]=sum/3;
		}
		for(int i=0; i<score.length;i++) {
			int rank=1;
			
			for(int j=0; i<score[i].length; j++) {
				if(score[i][3]<score[j][3])
					rank++;
			}
			score[i][4]=rank;
		}
		for(int i=0; i<score.length; i++) {
			for(int j=0; j<score[i].length; j++) {
				System.out.println(score[i][j] + " ");
			}
			System.out.println();
		}
	}

}
