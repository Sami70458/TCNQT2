package TCS;

import java.util.Scanner;

public class NoOfSundays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String day = sc.next();
        int num = sc.nextInt();

        String str[] = {"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};

        int i;

        for(i = 0; i < str.length; i++){
            if(str[i].equals(day)){
                break;
            }
        }

        int firstSunday = 6 - i;

        int ans = 0;

        if(num > firstSunday){
            ans = 1 + (num - firstSunday - 1) / 7;
        }

        System.out.println(ans);
    }
}