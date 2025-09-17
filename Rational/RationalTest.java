package Rational;
import java.util.Scanner;

public class RationalTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first rational number: ");
        Rational r1 = new Rational(input.next(), input.next());
        
        System.out.println("Enter the first rational number: ");
        Rational r2 = new Rational(input.next(), input.next());

        Rational sum = r1.add(r2);
        Rational difference = r1.subtract(r2);
        Rational product = r1.multiply(r2);
        Rational quotient = r1.divide(r2);

        System.out.println(r1.toString() + " + " + r2.toString() + " = " + sum.toString());
        System.out.println(r1.toString() + " - " + r2.toString() + " = " + difference.toString());
        System.out.println(r1.toString() + " * " + r2.toString() + " = " + product.toString());
        System.out.println(r1.toString() + " / " + r2.toString() + " = " + quotient.toString());
        System.out.println(r2.toString() + " is " + r2.doubleValue());
    }
}
