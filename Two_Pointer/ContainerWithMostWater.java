package Two_Pointer;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};

        int l = 0, r = height.length - 1;

        int maxWater = 0;

        while(l<r){
            int h = Math.min(height[l],height[r]);

            int w = r - l;

            int area = h * w;

            maxWater = Math.max(maxWater,area);

            if(height[l]<height[r]){
                l++;
            }else{
                r--;
            }
        }

        System.out.println(maxWater);
    }
}
