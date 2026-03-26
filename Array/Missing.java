package Array;

import java.util.Scanner;

public class Missing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        
        for(int i = 0 ; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int total = ((n+1)*(n+2))/2;
        int sum = 0;

        for(int i = 0 ; i<arr.length; i++){
            sum+=arr[i];
        }

        int ans = total-sum;

        System.out.println("Missing number is "+ ans );
    }
}
