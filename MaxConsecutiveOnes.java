import java.util.*;

public class MaxConsecutiveOnes{
    public static void main(String[] args){
        //maximum consecutive ones
        int nums[] = {1,1,0,0,1,1,1,1,0};

        int count = 0, max = 0;

        //iterate over nums
        for(int i = 0; i<nums.length; i++){
            //count ones, reset "count" if encounter 0
            if(nums[i] == 1){
                count++;
                
            }
            else{
                count = 0;
                continue;
            }

            //check/update max
            if(max < count){
                max = count;
            }
        }

        System.out.println("Maximum number of consecutive ones is "+ max);
    }
}
