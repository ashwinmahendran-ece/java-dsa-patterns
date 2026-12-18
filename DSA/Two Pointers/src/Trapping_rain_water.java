import java.util.Scanner;

public class Trapping_rain_water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the values in the array: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int left=0;
        int right=arr.length-1;

        int leftmax=arr[left];
        int rightmax=arr[right];
        int water=0;

        while(left<right){
            if(leftmax < rightmax){
                left++;
                leftmax=Math.max(leftmax,arr[left]);
                water+=leftmax-arr[left];
            }
            else{
                right--;
                rightmax=Math.max(rightmax,arr[right]);
                water+=rightmax-arr[right];
            }
        }
        System.out.println(water);
    }
}
