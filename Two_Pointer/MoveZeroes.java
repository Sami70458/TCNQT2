package Two_Pointer;

import java.util.Arrays;

//move all zeroes to end and maintain the order also
public class MoveZeroes {
    public static void main(String[] args) {
        int[] arr = {1,0,3,0,4,0,6,8};

        int pos = 0;

        for(int i = 0; i<arr.length; i++){
            if(arr[i]!=0){
                int temp = arr[pos];
                arr[pos] = arr[i];
                arr[i] = temp;
                pos++;
            }
            
        }

        System.out.println(Arrays.toString(arr));
    }
}
