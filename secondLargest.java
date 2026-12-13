
import java.util.Scanner;

public class secondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int large = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            if(arr[i] > large){
                second = large;
                large = arr[i];
            }
            else if(arr[i] > second && arr[i]!= large){
                second = arr[i];
            }
        }
        if(second == Integer.MIN_VALUE){
            System.out.println("Second largest does not exists");
        } 
        else{
            System.out.println("Second largest:" + second);
        }
    }
}
