import java.util.Scanner;

public class average_marks {
    public static void main(String [] args){
        Scanner sc=new Scanner(System .in );

        int n=sc.nextInt();
        int marks[]= new int[n] ;
        for (int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }
       long sum =0;
        // for sum of the element we take sum variable as long;
        for (int i=0;i<n;i++){

                sum=sum+marks[i];

        }
        System.out.println("Average of all marks "+sum/n);

        //System.out.println("min marks:"+min);
        }}

