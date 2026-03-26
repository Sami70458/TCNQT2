package TCS;

import java.util.*;

public class TwoFourWheeler {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);



        int V = sc.nextInt(); //no. of vehicles
        int W = sc.nextInt(); // no. of wheels

        /*
        
        Constraints

        2 <= W
        W%2=0
        V<W

        Print "Invalid INPUT" otherwise
        
        */

        if(W<2 || W%2 !=0 || V>=W ){
            System.out.println("Invalid Input");
        }

        int twoWheelers = (4*V - W) / 2; // (4*V - W) /2
        int fourWheelers = V-twoWheelers;

        System.out.println("Two Wheelers: " + twoWheelers);
        System.out.println("Four Wheelers: " + fourWheelers);




    }
}
