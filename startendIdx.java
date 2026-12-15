public class startendIdx {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30};

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                System.out.print("Start: " + i);
                System.out.print(" \nEnd: " + j);
                System.out.print(" \nSubarray: ");

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                System.out.println();
            }
        }
    }
}