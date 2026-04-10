package assignment_1;

public class PrimeNumber {
    public static void main(String[] args) {
        int num = 13;
        boolean isPrime = true;
        if(num<=1){
            isPrime = false;
        }
        else{
            for(int i=2 ;i<num/2;i++){
                if(num%i==0){
                    isPrime = false;
                    break;
                }
            }
        }
        if(isPrime==false){
            System.out.println(num + " is Not Prime number");
        }
        else{
            System.out.println(num + " is Prime number");
        }
    }
}
