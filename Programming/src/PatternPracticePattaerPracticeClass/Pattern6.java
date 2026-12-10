package PatternPracticePattaerPracticeClass;

public class Pattern6 {
	public static void main(String[]args){
		int num = 5;
		
		for(int i = 1; i <= num; i++) {
			int m = i;
			int n = num*2;
			for(int j = 1; j <= num; j++) {
				
				if(j % 2 != 0) {
					System.out.print(m+" ");
					m = m + num*2;
					}
				else {
					System.out.print(n +" ");
					n = n * 10;
				}
			}
			System.out.println();
		}
	}
}
