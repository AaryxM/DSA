import java.util.*;
public class UnionSortedArrays {
  public static void main(String[] args) {
    int nums1[] = {3, 4, 6, 7, 9, 9};
    int nums2[] = {1, 5, 7, 8, 8};
        int i = 0, j = 0;
        List<Integer> result = new ArrayList<>();

        while(i!=nums1.length && j!=nums2.length ){
            if(nums1[i] == nums2[j]){
                result.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j]){
                result.add(nums1[i]);
                i++;
            }
            else{
                //nums2[j]<nums1[i]
                result.add(nums2[j]);
                j++;
            }
        }

        while(i<nums1.length){
            result.add(nums1[i]);
            i++;
        }
        while(j<nums2.length){
            result.add(nums2[j]);
            j++;
        }


  
  }
}
