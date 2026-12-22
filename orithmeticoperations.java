import java.util.Scanner;
class orithmeticoperations{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter A value: ");
int A = sc.nextInt();
System.out.println("Enter B value: ");
int B = sc.nextInt();
int sub = A + B;
int add = A - B;
int mul = A * B;
int div = A / B;
int mod = A* B;
System.out.println("Addition value is: " + sub);
System.out.println("Substraction value is: " + add);
System.out.println("Multiplication value is: " + mul);
System.out.println("Divition value is: " + div);
System.out.println("Modulus value is: " + mod);
sc.close();
}
}
