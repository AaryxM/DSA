import java.util.*;

public class RotateLeftByOne{
    public static void main(String args[]){
        //Left Rotate array by 1 place

        int nums[] = {1,2,3,4,5}; //expected output: {2,3,4,5,1}

        //temporarily store first value
        int temp = nums[0];

        //shift the rest of the values by one step towards left
        for(int i = 0; i<nums.length-1; i++){
            nums[i] = nums[i+1];
        }

        //put the first value at the end
        nums[nums.length-1] = temp;

        for(int i = 0; i<nums.length; i++){
            System.out.print(nums[i] + "\t");
        }
    }
}
