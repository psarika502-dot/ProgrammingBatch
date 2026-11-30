package BasicProgram;
import java.util.Scanner;

public class FindPower {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Exponential: ");
		int exp = sc.nextInt();
		System.out.print("Enter Base: ");
		int base = sc.nextInt();
		System.out.print(findPower(exp,base));
	}
	public static int findPower(int exp,int base) {
		int power = 1;
		for( ; exp > 0; exp--) {
			power = power * base;
		}
		return power;
	}
}
