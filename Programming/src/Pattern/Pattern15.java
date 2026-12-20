package Pattern;

public class Pattern15 {
	public static void main(String []agrs) {
		int num = 3;
		for(int  i = 1; i <num*2; i++) {
			for(int j = 1; j < num*2; j++) {
				if(j==1 || j==num*2-1|| i==j || i+j == num*2) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.println();
		}

	}

}
