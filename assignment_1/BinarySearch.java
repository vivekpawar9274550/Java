package assignment_1;

public class BinarySearch {
    public static void main(String[] args) {
        int [] arr = {6,3,4,2,1,5};
        int search = 4;
        boolean isFound = false;
        int i = 0;
        
        for(i=0;i<arr.length;i++){
            if(arr[i] == search){
                isFound = true;
                break;
            }
        }   
        if(isFound == true){
            System.out.println("Element " + search + " found at location " + i );
        }
        else{
            System.out.println("Element " + search + " not found");
        }
    }
}
