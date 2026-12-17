import java.util.*;
/**
 * bubble_sort
 */

public class bubble_sort {
    public static void main(String[] args) {

        int arr[] = {4, 2, 7, 1, 3};
        int steps = 0;
        //bubble sort

        int unsorted_till_index = arr.length - 1;
        //assuming the list is unsorted!
        Boolean sorted = false;

        //iterating through the list while its not sorted
        while(!sorted){
            sorted = true;
            //assume its sorted so that later if there unsorted elements we can just false it

            //now through the items till the sorted pt is reached
            for(int i = 0; i<unsorted_till_index; i++){
                steps++;
                //check current and next value
                if(arr[i]>arr[i+1]){
                    //swap it if not ascending and set sorted to false
                    int temp = arr[i+1];
                    arr[i+1] = arr[i];
                    arr[i] = temp;
                    sorted = false;
                }
                //else do nothing
            }
            unsorted_till_index--;
        }

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

        System.out.println("Steps = "+steps);
    }
    
}
