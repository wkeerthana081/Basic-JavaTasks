import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter starting number:");
        int n1 = sc.nextInt();
        System.out.println("Enter second number:");
        int n2 = sc.nextInt();
        for(int n  = n1; n <= n2; n++){
            int count = 0;

            for(int i = 1; i<= n; i++){
                if(n%i==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(n + " ");
            }
        }
    }
}
