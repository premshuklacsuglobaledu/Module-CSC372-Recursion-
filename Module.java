import java.util.Scanner;


public class Module {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] nums = new int[5];
        System.out.println("Enter five numbers to multiply, please: ");

        fillArray(nums, 0, input);

        int product = multiply(nums, 0);
        System.out.println("The multiplication of all numbers: " + product);
    }

    public static void fillArray(int[] arr, int index, Scanner input) {
        if (index == arr.length) {
            return;
        }
        arr[index] = input.nextInt();
        fillArray(arr, index + 1, input);
    }

    public static int multiply(int[] arr, int index) {
        if (index == arr.length) {
            return 1;
        }

        return arr[index] * multiply(arr, index + 1);
    }
}
