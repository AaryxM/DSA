import java.util.*;

public class RotateLeftByK{
    public static void main(String args[]){
        //left rotate array by k places

        int nums[] = {1,2,3,4,5}; 
        int k = 2; //assuming k is 2
        //expected output: {3,4,5,1,2}

        //reducing k (in case k > length of the given array)
        k = k%nums.length;

        //temporarily store starting k elements 
        int temp[] = new int[k];

        for(int i = 0; i<k; i++){
            temp[i] = nums[i];
        }
        
        //shift the remaining elements towards left k times
        for(int i = 0; i<nums.length-k; i++){
            nums[i] = nums[k+i];
        }


        //put back the temp elements at the end of the array
        for(int i = 0; i<temp.length; i++){
            nums[k+i+1] = temp[i];
        }

        for(int j = 0; j<nums.length; j++){
            System.out.print(nums[j] + "\t");
        }
        
    }
}
