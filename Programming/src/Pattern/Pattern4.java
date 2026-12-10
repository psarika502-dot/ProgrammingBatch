package Pattern;

public class Pattern4 {
	public static void main(String[]args) {
		int num = 3; 
		for(int i = 1; i < num*2; i++) {
			for(int j = 1; j < num*2; j++) {
				if(i==1 || j==1 || i==num+2 || j==num+2) {
					System.out.print("* ");
				}
				else System.out.print("  ");
			}
			System.out.println();
		}
	}
}
