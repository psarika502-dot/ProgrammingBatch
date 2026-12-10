package Pattern;

public class Pattern3 {
	public static void main(String[]args) {
		int num = 3;
		for(int i = 1; i < num*2; i++) {
			for(int j = 1; j < num*2; j++) {
				if(i==1 || j==1) {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
}
