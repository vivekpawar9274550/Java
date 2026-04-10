package assignment_1;

public class SortNumber {
    public static void main(String[] args) {
        int [] arr = {6,3,4,2,1,5};
        
        for(int i = 0; i < arr.length-1; i++){
            for(int j = 0; j<arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;    
                }
            }
        }

        System.out.println("Sorted array : ");
        for(int i =0; i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}