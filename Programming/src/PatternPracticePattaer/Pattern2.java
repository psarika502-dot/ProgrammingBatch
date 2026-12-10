package PatternPracticePattaer;

public class Pattern2 {
	public static void main(String[]agrs) {
		int num = 5;
		for(int i = 1; i<=num; i++) {
			int m = i;
			int n = 2;
			for(int j = 1; j<num*2; j++) {
				if(i+j>num && j-i<num) {
					if(j<=num) System.out.print(m-- +" ");
				else System.out.print(n++ +" ");
				}
				else System.out.print("  ");
			}
			System.out.println();
		}
	}
}
