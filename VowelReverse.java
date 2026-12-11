import java.util.Scanner;

public class VowelReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            while (left < right &&  "aeiouAEIOU".indexOf(arr[left]) == -1) {
                left++;
            }
            while (left < right && "aeiouAEIOU".indexOf(arr[right]) == -1) {
                right--;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println("Result: " + new String(arr));
        sc.close();
    }
}

