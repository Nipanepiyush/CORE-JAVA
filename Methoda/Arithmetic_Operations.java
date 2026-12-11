/* Peform Arithmetic operation using methods use different methods for each operations */

public class Arithmetic_Operations {

    public static int Addition(int a, int b) {
        int add = a + b;
        return add;
    }

    public static int Subtraction(int a, int b) {
        int sub = a - b;
        return sub;
    }

    public static int Multiplication(int a, int b) {
        int mul = a * b;
        return mul;
    }

    public static int Division(int a, int b) {
        int div = a / b;
        return div;
    }

    public static int Modolous(int a, int b) {
        int mod = a % b;
        return mod;
    }

    public static void main(String[] args) {
        System.out.println("|| ARITHMETIC OPERATIOONS ||");

        int res1 = Addition(10, 15),
                res2 = Subtraction(98, 65),
                res3 = Multiplication(15, 24),
                res5 = Modolous(3, 5);

        double res4 = Division(61, 2);
        System.out.println();
        System.out.println("ADDITION IS: " + res1);
        System.out.println("SUBTRACTION IS: " + res2);
        System.out.println("MULTIPLICATION IS: " + res3);
        System.out.println("DIVISION IS: " + res4);
        System.out.println("MODOLOUS IS: " + res5);
    }
}
