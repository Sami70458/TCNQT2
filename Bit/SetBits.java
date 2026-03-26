package Bit;

public class SetBits {
    public static void main(String[] args) {
        int n = 4;

        int count = 0;
        

        while(n>0){
            count += n & 1;
            n = n >> 1;
        }

        System.out.println(count);
    }
}
