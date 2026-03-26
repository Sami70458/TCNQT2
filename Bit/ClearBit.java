package Bit;

//Make the kth bit 0

public class ClearBit {
    public static void main(String[] args) {

        //Formula n & ~(1<<k)

        int n = 5;

        int k = 2;


        int ans = n & ~(1<<k);

        System.out.println(ans);
    }
}
