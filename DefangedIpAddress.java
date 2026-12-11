import java.util.Scanner;

public class DefangedIpAddress{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter IP Address : ");
        String str = s.next();
        String result = str.replaceAll("\\.", "[.]");
        System.out.println("Result : " + result);
        s.close();
    }
}