package BasicProgram;

import java.util.Scanner;

//89 => 8^1 + 9^2 => 8+81 => 89

public class CheckDisariumNumber {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a value: ");
		int num = sc.nextInt();
	}
	//creating a method to check disarium or not
	public static boolean checkDisariumNumber(int num) {
		int temp = num;
		int temp2 = num;
		int count = 0;
		while(num != 0) {
			count++;
			temp/=10;
		}
		int exp = count;
		for( ; exp > 0; exp--) {
			
		}
	}
}
