import java.util.Scanner;

public class BetwiseOperation2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number :");
        int num = sc.nextInt();

        System.out.println("enter shift position :");
        int shift = sc.nextInt();

        int result = num << shift;

        System.out.println("results after left shift :" + result);

        sc.close();
    }
}
