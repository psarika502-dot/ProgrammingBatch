package PatternPracticePattaer;

public class Pattern1 {
	public static void main(String[]agrs) {
		int num = 4;
		int m = 1;
		for(int i = 1; i <= num; i++) {
			for(int j = 1; j <= num; j++) {
				if(i>=j) {
					if((i+j)%2==0||i==j) {
						System.out.print(m+" ");
					}
					else {
						System.out.print(m-m+" ");
					}
				}

			}
			System.out.println();
		}
	}

}
