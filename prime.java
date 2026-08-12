import java.util.*;
public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c=0;
        //if(n>1){
            for(int i=1;i<=n;i++){
                if(n % i ==0){
                    c++;
                }
            }
        //}
        if(c==2){
            System.out.println("Prime");

        }else 
            System.out.println("Not Prime");
    }
}
