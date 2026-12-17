
public class selection_sort {
    public static void main(String[] args) {
        int arr[] = {4, 2, 7, 1, 3};
        int steps = 0; // two types -> swapping element + comparing two elements

        //selection sort
        
        //initializing...
        int lowest_val_so_far = arr[0];
        int lowest_val_index = 0;
        int last_sorted_index = 0;
        
    
        //iterate till its sorted
        while(last_sorted_index != arr.length-1){

            lowest_val_so_far = arr[last_sorted_index];
            lowest_val_index = last_sorted_index;

            //now actually iterating through the elements
            for(int i = last_sorted_index+1; i<arr.length; i++){

                steps++; //comparision step

                //look for the lowest value
                if(lowest_val_so_far>arr[i]){
                    //update the "lowest value so far" if a smaller value is found
                    lowest_val_so_far = arr[i];
                    lowest_val_index = i;
                    //and move on 
                }
            }

            //after finding the lowest value we swap it with the last sorted index
            int temp = arr[lowest_val_index];
            arr[lowest_val_index] = arr[last_sorted_index];
            arr[last_sorted_index] = temp;

            steps++; //swapping step

            //then update the last sorted index
            last_sorted_index++;
            
        }

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

        System.out.println("Steps = " + steps);
        
    }
}
