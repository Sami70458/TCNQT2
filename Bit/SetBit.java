package Bit;

//set the kth bit

public class SetBit {
    public static void main(String[] args) {
        
        //Formula n | (1<<k)

        int n = 4;

        int k = 1;


        int ans = n | (1<<k);

        System.out.println(ans);
    }
}
