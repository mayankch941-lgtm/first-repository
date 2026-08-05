import java.util.Scanner;

public class min_values {
    public static void main(String [] args){
        Scanner sc=new Scanner(System .in );

        int n=sc.nextInt();
        int marks[]= new int[n] ;
        for (int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }
        int min=marks[0];
        for (int i=0;i<n;i++){
            if(marks[i]<min){
                min=marks[i];
            }
        }
        System.out.println("min marks:"+min);}}

