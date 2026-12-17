import java.util.*;
public class Container_with_most_water{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n =sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the values of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=arr.length-1;

        int height=0;
        int width=0;
        int area=0;
        int max_area=0;

        while(left<right){
            height = Math.min(arr[left],arr[right]);
            width = right-left;

            area = height * width;

            max_area = Math.max(max_area,area);

            if(arr[left] < arr[right]){
                left++;
            }
            else{
                right--;
            }
        }
        System.out.println(max_area);
    }
}