import java.util.*;
public class FizzBuzz_Question {
    static String fizzOperation(int num){
        if(num%3==0 && num%5==0){
            return "FizzBuzz";
        }else if(num%3==0){
            return "Fizz";
        }else if(num%5==0){
            return "Buzz";
        }else{
            return "Please enter a number which is divisible by 3 or 5";
        }
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int num = s.nextInt();
        System.out.println(fizzOperation(num));
        s.close();
    }
    
}
