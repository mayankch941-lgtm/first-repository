import java.util.Scanner;

public class remove_duplicate_from_sorted_array {
    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x=0;
        int arr[]= new int[n] ;
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            }
            int k = 1;
            for (int i = 1; i < n ; i++) {
                if (arr[i] != arr[i - 1]) {
                    arr[k] = arr[i];
                    x=k++;
                }
            }
        for (int i = 0; i < x+1 ; i++) {


            System.out.print(arr[i]);
        }}
    }





