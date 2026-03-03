import java.util.Arrays;

public class ThreeSumClosest {
    static void main() {
//        int[] nums ={-1,2,1,-4};
//       int target = 1;
        int[] nums ={-1,2,1,-4};
        int target = 2;
//        int[] nums ={-1,2,1,-4};
//        int target = -1;
       /*int[] nums ={0,0,0};
       int target = 0;*/
        int result = threeSum(nums, target);
        System.out.println(result);

    }

    private static int threeSum(int[] nums, int target) {
        int n = nums.length ;
        if(n<3)
            return -1;
        Arrays.sort(nums);
        int closestSum = nums[0]+nums[1]+nums[2];
        for(int i = 0; i < n; i++){
            int j = i+1, k = n - 1;
            while(j<k) {
                int sum = nums[i] + nums[j] + nums[k];
                if(Math.abs(target - closestSum) > Math.abs(target - sum)){
                    closestSum  = sum;
                }
                if(sum == target){
                    return sum;
                }
                else if(sum<target){
                    j++;
                }
                else
                    k--;
            }
        }
        return closestSum;
    }
}
