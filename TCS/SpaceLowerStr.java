package TCS;

import java.util.Scanner;

public class SpaceLowerStr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        StringBuilder res = new StringBuilder();

        for(int i = 0; i<str.length();i++){
            char ch = str.charAt(i);

            if(Character.isUpperCase(ch)){
                if(i!=0){
                    res.append(" ");
                }
                res.append(Character.toLowerCase(ch));
            }else{
                res.append(ch);
            }
        }

        System.out.println(res.toString());
    }
}
