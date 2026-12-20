package PatternPracticePattaerPracticeClass;
import java.util.Scanner;
public class Problem {
	public static void main(String []args) {
		String s = "aabbc";
		Frequecy(s);
	}
	public static void Frequecy(String s) {
		String res = "";
		for(int i = 1; i < s.length(); i++) {
			int count = 0;
			char ch1 = s.charAt(i);
			for(int j = i+1; j<s.length(); j++) {
				char ch2 = s.charAt(j);
				if(ch1 == ch2) {
					count++;
				}
			}
			if(count == 0) res+=ch1;
		}
		System.out.println(res);
	}
}
