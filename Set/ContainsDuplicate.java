package Set;

import java.util.HashSet;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {2,3,4,1};

        HashSet<Integer> set = new HashSet<>();

        boolean isDuplicate = false;

        for(int num : nums) {
            if(!set.add(num)){
                isDuplicate = true;
            }
        }

        System.out.println(isDuplicate);
    }
}
