package BasicProgram;

public class CountNumberOfDigits {
	public static void main(String []args) {
		int num = 3126;
		int count = 0;
		while(num!=0) {
			count++;
			num/=10;
		}
		System.out.println(count);
	}
}
	