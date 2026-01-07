import java.util.Scanner;
class pos_neg {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        if(a > 0) {
          System.out.println("Positive");
        }
        else if(a < 0) {
          System.out.println("Negetive");
        }
        else {
          System.out.println("Zero");
        }
    }
}
