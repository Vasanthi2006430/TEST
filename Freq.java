import java.util.Scanner;

public class Freq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String replace="";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            for (int j =s.length()-1; j>=0; j--) {
                if (s.charAt(j) == c) {
                     replace = s.replace(Character.toString(c), "");

                }
            }
        }
        System.out.println(replace);
        
    }
}
