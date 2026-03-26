package Stack;

import java.util.Arrays;
import java.util.Stack;

public class NextSmallerElement {
    public static void main(String[] args) {
        int[] nums = {4,5,2,10};
        int n = nums.length;

        int[] result = new int[n];
        Arrays.fill(result, -1);

        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i>=0 ; i--){
            while(!st.isEmpty() && st.peek() >= nums[i]){
                st.pop();
            }

            if(!st.isEmpty()){
                result[i] = st.peek();
            }

            st.push(nums[i]);
        }

        for(int x  : result){
            System.out.println(x + " ");
        }
    }
}

