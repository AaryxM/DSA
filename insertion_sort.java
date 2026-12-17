import java.util.*;

public class insertion_sort{
    public static void main(String[] args) {
        int arr[] = {4, 2, 7, 1, 3};
        int steps = 0;

        //all the unsorted ones
        for(int i = 1; i<arr.length; i++){
            int j;
            //the current element which we will be comparing against.

            int current = arr[i];

            for(j = i; j>0; j--){
                if(current < arr[j-1]){
                    //if current is greater than the previous element, shift the previous element to the right
                    arr[j] = arr[j-1];
                    steps++;
                }
                else{
                    //else break the loop and keep element as it is.
                    break;
                }
            }
            //place the current element after all comparisions and shifting is done!
            arr[j] = current;
            steps++;
        }

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
        System.out.println("Steps = "+steps);
    }
}
