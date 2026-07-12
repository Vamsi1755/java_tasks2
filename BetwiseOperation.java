import java.util.Scanner;

public class BetwiseOperation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first no :" );
        int num1 = sc.nextInt();

        System.out.println("enter secon no :" );
        int num2 = sc.nextInt();

        System.out.println("betwise and :" + (num1 & num2));
        System.out.println("betwise or :" + (num1 | num2));
        System.out.println("betwise xor :" + (num1 ^ num2));  
        
        sc.close();
    }
}
