package BasicProgram;
import java.util.Scanner;
//153 => 1^3 + 5^3 + 3^3 = 1 + 125 +27 => 153 

public class CheckArmStrongNumber {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num = sc.nextInt();
		int temp2 = num;
		int temp = num;
		int count = 0;
		int sum = 0;
		while(temp != 0) {
			count++;
			temp/=10;
		}
//		System.out.println(count);
//		System.out.println(num==sum);
		
		while(temp2 !=0 ) {
			int rem = temp2 % 10;
			int exp = count;
			int power = 1;
			int base = rem;
			for( ; exp > 0; exp--) {
				 power = power * base;
			}
			sum+=power;
			temp2/=10;
		}
		if(num == sum) System.out.println("Is A Armstrong Number");
		else System.out.println("Is Not a Armstrong Number");
	}

}
