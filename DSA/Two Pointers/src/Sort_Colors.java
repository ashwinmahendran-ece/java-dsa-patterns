import java.util.Arrays;
import java.util.Scanner;

public class Sort_Colors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter the values in the array: ");
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }

        int low=0;
            int mid=0;
            int high=nums.length-1;
            while(mid<=high){
                if(nums[mid]==0){
                    nums[mid]=nums[low];
                    nums[low]=0;
                    low++;
                    mid++;
                }
                else if(nums[mid]==1){
                    mid++;
                }
                else if(nums[mid]==2){
                    nums[mid]=nums[high];
                    nums[high]=2;
                    high--;
                }
            }
            System.out.println(Arrays.toString(nums));
    }
}
