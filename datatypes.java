import java.util.Scanner; 
class main {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your Name:");
        String name = sc.nextLine();
        
        System.out.print("enter your age:");
        int age = sc.nextInt();

        System.out.print("enter your salary:");
        double salary = sc.nextDouble();

        System.out.println("Your name is: " + name);
        System.out.println("Your age is: " + age);
        System.out.println("Your salary is: " + salary);

        
        sc.close();


    }
}
