package PatternPracticePattaerPracticeClass;

public class Pattern5 {
	public static void main(String[]agrs) {
		int num = 3;
			for(int i = 1; i<=num; i++) {
//			int n = 1;
			int m = i-1;
			for(int j = 1; j<num*2; j++) {
//				int m = 1;
				if(i+j > num && j-i < num) {
					if(j<=num) {
						System.out.print(i+j-num);	
					}
				else {
					System.out.print(i-1);
				}
			}
				else {
					System.out.print(" ");
				}
		}
			System.out.println();
		}
	}
}
