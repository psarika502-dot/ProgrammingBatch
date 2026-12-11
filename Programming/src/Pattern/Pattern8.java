package Pattern;

public class Pattern8 {
	public static void main(String[]agrs) {
		int num = 3;
		for(int i = 1; i < num*2; i++) {
			for(int j = 1; j < num*2; j++) {
				if(i+j <= num*2) System.out.print("* ");
			}
			System.out.println();
		}
	}

}
