public class Main{
    public static void main(String[] args){
        int number = 5;
        String numberStatus = number>=0 ? "positive number" : "negative number";
        System.out.println(numberStatus);

        String evenOddStatus = number % 2 == 0 ? "even number" : "odd number";
        System.out.println(evenOddStatus);

        int squre = number*number;
        System.out.println("squre of the number :"+squre);

        int factorialNumber ;
        int sum =1;
        for(int i = 1;i <= number; i++){
             sum = i*sum;
        }
        System.out.println("factorialNumber :"+sum);
    }
}