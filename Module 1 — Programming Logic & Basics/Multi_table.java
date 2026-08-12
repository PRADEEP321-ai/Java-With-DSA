import java.util.Scanner;

public class Multi_table {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Multiplication table Number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.println(n + " x " + i + " = 45" + n*i);
        }

        sc.close();
    }
}
