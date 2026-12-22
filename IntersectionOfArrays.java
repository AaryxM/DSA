import java.util.*;
class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        List<Integer> result = new ArrayList<>();

        while(i<nums1.length && j<nums2.length){
            if(nums1[i] == nums2[j]){
                result.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]>nums2[j]){
                j++;
            }
            else{
                i++;
            }
        }
        int arr[] = new int[result.size()];
        for(int k = 0; k<arr.length; k++){
            arr[k] = result.get(k);
        }
        return arr;
    }

}
