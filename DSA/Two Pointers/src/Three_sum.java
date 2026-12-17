import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Three_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the values in the array: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<n-2;i++) {

            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            int left=i+1;
            int right=arr.length-1;

            while (left < right) {
                if (arr[i] + arr[left] + arr[right] == 0) {
                    list.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    while(left<right && arr[right]==arr[right-1]) right--;
                    while(left<right && arr[left]==arr[left+1]) left++;
                    left++;
                    right--;
                }
            else if (arr[i] + arr[left] + arr[right] > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        System.out.println(list);
    }
}
