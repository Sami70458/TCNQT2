package TCS;
// if no. of # and * are equal , then it's a valid string
// # = *  , Output = 0
// # < * , Output = positive
// # > * , Output = negative
public class ValidString {
    public static void main(String[] args) {
        String s = "**##****#*#";

        int count1 = 0, count2 = 0;

        int ans = 0;

        for(int i = 0 ; i<s.length(); i++){
            if(s.charAt(i)=='*'){
                count1++;
            }else{
                count2++;
            }
        }

        if(count1==count2){
            ans = 0;
        }else{
            ans = count1 - count2;
        }

        System.out.println(ans);
    }
}
