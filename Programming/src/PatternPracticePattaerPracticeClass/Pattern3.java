package PatternPracticePattaerPracticeClass;

public class Pattern3 {
	public static void main(String []agrs) {
		int num = 3;
		for(int i = 1; i < num*2; i++) {
			int m = 1;
			for(int j = 1; j < num*2; j++) {
				if(i+j <= num*2) {
					System.out.print((i+j-1)+" ");
				}
				else {
					System.out.print((m++)+" ");
				}
				
			}
			System.out.println();
		}
	}

}
