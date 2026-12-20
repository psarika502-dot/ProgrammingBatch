package PatternPracticePattaerPracticeClass;

import java.util.Arrays;

public class StringProg {
	public static void main(String[]agrs) {
        String s1 = "listen#";
        String s2=  "sil#ent";
        System.out.println(checkAnagram(s1,s2));
	}
	public static boolean checkAnagram(String s1, String s2) {
			char[] ch1 = s1.toLowerCase().toCharArray();
			char[] ch2 = s2.toLowerCase().toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			
			return Arrays.equals(ch1, ch2);
	}

}
