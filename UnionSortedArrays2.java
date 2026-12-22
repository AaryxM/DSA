import java.util.*;
public class UnionSortedArrays2 {
  public static void main(String[] args) {
    int nums1[] = {3, 4, 6, 7, 9, 9};
    int nums2[] = {1, 5, 7, 8, 8};
        int i = 0, j = 0;
        List<Integer> result = new ArrayList<>();

        while(i!=nums1.length && j!=nums2.length ){
            if(result.contains(nums1[i])){
              i++;
            }
            else if(result.contains(nums2[j])){
              j++;
            }
            
            else{
              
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
        }

        while(i<nums1.length){
          if(result.get(result.size()-1) != nums1[i]){
            
            result.add(nums1[i]);
          
          }
            i++;
        }
        
        while(j<nums2.length){
          if(result.isEmpty() || result.get(result.size()-1) != nums2[j]){
            
            result.add(nums2[j]);
          
          }
            j++;
        }
        


  
  }
}
