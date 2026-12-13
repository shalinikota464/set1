
import java.util.Scanner;

class LongestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            String sub = "";

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                if (sub.indexOf(ch) != -1)
                    break;

                sub = sub + ch;

                if (sub.length() > max)
                    max = sub.length();
            }
        }

        System.out.println(max);
    }
}
