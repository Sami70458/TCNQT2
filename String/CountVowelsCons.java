package String;

import java.util.Scanner;

public class CountVowelsCons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        int vowels = 0;

        int cons = 0;

        for(char ci : str.toCharArray()){
            char c = Character.toLowerCase(ci);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                vowels++;
            }
            else{
                cons++;
            }
        }

        System.out.print(vowels + " " + cons);

    }
}
