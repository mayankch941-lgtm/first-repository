import java.util.Scanner;

public class max_value {
    public static void main(String [] args){
        Scanner sc=new Scanner(System .in );

        int n=sc.nextInt();
        int temp =0;
        int marks[]= new int[n] ;
        for (int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }
        int max=marks[0];
        for (int i=0;i<n;i++){
            if(marks[i]>max){
                max=marks[i];

            }
        }
        for (int i=0;i<n;i++){
            if(marks[i]==max){
            temp=i;
            }
        }
        //System.out.println("max marks:"+max);
        System.out.println(temp);
    }

}
