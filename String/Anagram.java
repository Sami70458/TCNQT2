package String;

import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();

        boolean isAnagram = true;

        if(s.length()!=t.length()){
            isAnagram = false;
        }
    }
}
