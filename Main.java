
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a name : ");
        String name = sc.nextLine();
        System.out.println("Hello bro " + name);
        int n=4;
        int na=0;
        boolean x=true;
        int i=0;
        
        while (i<=2) {

            System.out.print("Guess number 1 to 10 : ");
            int number = sc.nextInt();
            if (n == number) {
                na=number;
                System.out.println("win "+ name+ " beta congratulation!!");
                break;
             

            } else {
                System.out.println("TRy again , beta " +name);
            }
          i++;

        }
    }

}
