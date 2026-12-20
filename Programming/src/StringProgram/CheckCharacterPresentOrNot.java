package StringProgram;
import java.util.Scanner;

public class CheckCharacterPresentOrNot {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String: ");
		String s = sc.next();
		
		System.out.print("Enter Character: ");
		char ch = sc.next().charAt(0);
		
		System.out.println(checkCharacter(s,ch));
	}
	public static boolean checkCharacter(String s, char ch) {
		s = s.toLowerCase();
		for(int i = 0 ; i < s.length() ; i++) {
			if(ch == s.charAt(i)) {
				return true;
			}
		}
		return false;
	}

}
