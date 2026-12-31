import java.util.Scanner;

public class Operations {
    public static void main(String[] args) {
        System.out.println("Enter First Number:");
        Scanner sc =new Scanner(System.in);
        int num1= sc.nextInt();
        System.out.println("Enter Second Number:");
        int num2= sc.nextInt();

        int add=num1+num2;
        int sub=num1-num2;
        int multi=num1*num2;
        int div=num1/num2;

        System.out.println("Add:"+add);
        System.out.println("Sub:"+sub);
        System.out.println("Multi:"+multi);
        System.out.println("Div:"+div);

        sc.close();
    }
}



