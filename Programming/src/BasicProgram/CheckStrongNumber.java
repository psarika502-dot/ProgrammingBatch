package BasicProgram;
import java.util.Scanner; 

//145 is a strong number: 1! + 4! + 5! => 1+24+120=>145 
public class CheckStrongNumber {
	public static void main(String []agrs) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		System.out.println(checkStrongNumber(num));
	}
	//create a method
	public static boolean checkStrongNumber(int n ) {
		int temp = n;
		int sum = 0;
		while(temp != 0) {
			int rem = temp % 10;
			int mul = 1;
			for(int i = 1; i<= rem; i++) {
				mul*=i;
//				System.out.println(mul);
			}
			sum = sum + mul;
//			System.out.println(sum);
			temp/=10;
		}
		return n == sum;
	}

}
