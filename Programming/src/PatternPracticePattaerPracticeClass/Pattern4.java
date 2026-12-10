package PatternPracticePattaerPracticeClass;

public class Pattern4 {
	public static void main(String[]args) {
		int num=3;
		for(int i = 1; i< num*2; i++) {
			int m = 1;
			int n = num*2-i+1;
			for(int j = 1; j < num*2; j++) {
				
				if(i <= j) {
					System.out.print((m++)+" ");
				}
				else {
					
					System.out.print((n++)+" ");
					
				}
				
			}
			
			System.out.println();
		}
	}

}
