import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
        int a = sc.nextInt();
        
        for (int i = 0; i < a; i++) {
            int oddNum = 2 * i + 1;  
            System.out.print(oddNum);
            
            if (i < a - 1) {
                System.out.print(", ");
            }
        }
        sc.close();
    }
}
