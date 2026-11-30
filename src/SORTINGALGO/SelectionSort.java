public class SelectionSort {
    // public static void selection(int arr[]){
    //     for(int i=0; i<arr.length-1; i++){
    //         int minPos = i;

    //     for(int j=i+1; j<arr.length; j++){
    //         if(arr[minPos] > arr[j]){
    //             minPos = j;
    //         }
    //     }
    //     // swap 
    //     int temp = arr[minPos];
    //     arr[minPos] = arr[i];
    //     arr[i] = temp;
    //     }
    // }

    public static void selection(int arr[]){
        // for(int i=0; i<arr.length-1; i++){
        //     int minp = i;

        //     for(int j=i+1; j<arr.length; j++){
        //         if(arr[minp] > arr[j]){
        //             minp = j;
        //         }
        //     }

        //     int temp = arr[minp];
        //     arr[minp] = arr[i];
        //     arr[i] = temp;
        // }

        
        for(int i=0; i<arr.length-1; i++){
            int min = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[min] > arr[j]){
                    min = j;
                }
            } 
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void PrintArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();

    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        selection(arr);
        PrintArr(arr);

    } 
}
