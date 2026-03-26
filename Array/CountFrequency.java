package Array;

import java.util.HashMap;

public interface CountFrequency {
    public static void main(String[] args) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int[] arr = {3,4,2,3,3,4,5,2,2,5};
        for(int num : arr){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        for(int key : map.keySet()){
            System.out.println(key + "-> " + map.get(key) );
        }
    }
}
