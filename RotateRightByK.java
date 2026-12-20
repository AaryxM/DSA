public class RotateRightByK{
    public static void main(String args[]){
        //Rotate right by k places

        int nums[] = {1,2,3,4,5,6,7};
        int k = 3; //assuming k to be 3
        //expected output: {5,6,7,1,2,3,4}

        //splitting the array in two B: {5,6,7} and A: {1,2,3,4}
        //Before-> AB    After-> BA

        //temporarily saving A part
        int temp[] = new int[nums.length-k];

        for(int i = 0; i<temp.length; i++){
            temp[i] = nums[i];
        }

        //shifting the rest of it by k places
        for(int i = 0; i<k; i++){
            nums[i] = nums[nums.length-k+i];
        }

        //putting the temp (A) at the end 
        for(int i = 0; i<temp.length; i++){
            nums[k+i] = temp[i];
        }

        for(int i = 0; i<nums.length; i++){
            System.out.print(nums[i] + "\t");
        }

        //time complexity : O(N-K) + O(K) + O(N-K) = O(N)
        //Any other approach? yes. 3 reversal approach
    }
}
