package Pattern;

public class Pattern12 {
	public static void main(String[]agrs) {
		int num = 3;
		for(int  i = 1; i <num*2; i++) {
			for(int j = 1; j < num*2; j++) {
				if((i+j>num&& j-i<num) && (i+j < num*3 && i-j<num)) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.println();
		}
	}
	

}
