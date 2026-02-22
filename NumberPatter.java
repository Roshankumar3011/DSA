import java.util.*;
public class NumberPatter {
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
        System.out.print(" Enter a Number of Star : ");
        int numner=sc.nextInt();
        int num =1;
        for(int i=1;i<=numner;i++){
            for(int j=i;j<i+i;j++){
                System.out.print(num+ " ");
                num++;
            }
            
            System.out.println();
        }
    }
    
}
