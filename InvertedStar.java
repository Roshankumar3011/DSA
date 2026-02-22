import java.util.*;
public class InvertedStar { 
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print(" Enter a Number of Star : ");
        int numner=sc.nextInt();
        for(int i=numner; i>=1;i--){
            for (int j=1;j<=i ;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
}
