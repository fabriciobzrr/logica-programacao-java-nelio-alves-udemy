import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        int[] nums = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = input.nextInt();
        }

        for (int j = 0; j < n; j++) {
            if(nums[j] < 0) {
                System.out.println(nums[j]);
            }
        }


        input.close();
    }
}
