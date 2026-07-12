import java.util.Scanner;

public class BetwiseOperation3 {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);

        System.out.println("enter number :");
        int num = sc.nextInt();

        int Complement = ~num;

        System.out.println("enter original number :" + num);
        System.out.println("after complement :" + Complement);

        sc.close();
    }
}
