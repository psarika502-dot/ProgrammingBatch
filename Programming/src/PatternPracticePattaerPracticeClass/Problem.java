package PatternPracticePattaerPracticeClass;
import java.util.Scanner;
public class Problem {
	public static void main(String []args) {
		int num = 145;
		System.out.println(isPerfect(num));
	}
	public static boolean isPerfect(int num) {
		int temp = num;
		int sum = 0;
		while(temp != 0) {
			int rem = temp % 10;
			int mul = 1;
			for(int i = 1; i <= rem; i++) {
				mul = mul * i;
			}
			sum +=mul;
			temp/=10;
		}
		return num == sum;
		
	}
}
