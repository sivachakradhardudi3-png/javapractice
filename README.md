import java.util.Scanner;
class Bigger{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Value: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Value: ");
        int b = sc.nextInt();

        System.out.print("Enter Thrid Value: ");
        int c = sc.nextInt();

        if(a > b && a > c){
            System.out.print("Entered " + a + " is Bigger value");
        }
        else if(b>c){
            System.out.print("Entered " + b + " is Bigger value");
        }
        else{
            System.out.print("Entered " + c + " is Bigger value");
        }
        sc.close();
    }
}
