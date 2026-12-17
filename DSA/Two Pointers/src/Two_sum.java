import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Two_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n =sc.nextInt();

        System.out.println("Enter the target value: ");
        int target = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter the values in the array: ");
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<n;i++){
            int needed = target - nums[i];

            if(set.contains(needed)){
                System.out.println("Pair found : "
                        + nums[i] + " " + needed);
                return;
            }
            set.add(nums[i]);
        }
        System.out.println("Pair not found");
    }
}
