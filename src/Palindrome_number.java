
import java.util.Scanner;

    public class Palindrome_number {
        public static void main(String[] args ){
            Scanner sc=new Scanner(System.in);
            int n =sc.nextInt();
            int x=n;
            int rev=0;
            while (n>0){
                int d=n%10;
                rev=rev*10+d;
                n=n/10;
            }
            if (rev==x){
            System.out.println("pal no");
            }
            else
            {
                System.out.println("not pal");
            }
        }
    }

