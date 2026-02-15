package beginner;
import java.util.*;

public class calculator {
    static void main(String args[] ) {
        Scanner in = new Scanner(System.in);
        while (true){
            System.out.println("========================");
            System.out.println("Enter your choice: ");
            System.out.println("1. Add 2 numbers");
            System.out.println("2. Subtract 2 numbers");
            System.out.println("3. Divide 2 numbers");
            System.out.println("4. Multiply 2 numbers");
            System.out.println("5. sqrt of a number");
            System.out.println("6. exponent a number");
            System.out.println("7. unit conversion");
            System.out.println("8. temperature conversion");
            System.out.println("9. Exit ");
            System.out.println("=========================");
            int choice = in.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter 1st number: ");
                    int n1 = in.nextInt();
                    in.nextLine();
                    System.out.print("Enter 2nd number: ");
                    int n2 = in.nextInt();
                    in.nextLine();
                    System.out.println(sum(n1, n2));
                    break;

                case 2:
                    System.out.print("Enter 1st number: ");
                    int a = in.nextInt();
                    in.nextLine();
                    System.out.print("Enter 2nd number: ");
                    int b = in.nextInt();
                    in.nextLine();
                    System.out.println(difference(a,b));
                    break;

                case 3:
                    System.out.print("Enter 1st number: ");
                    int c = in.nextInt();
                    in.nextLine();
                    System.out.print("Enter 2nd number: ");
                    int d = in.nextInt();
                    in.nextLine();
                    System.out.println(divide(c,d));
                    break;

                case 4:
                    System.out.print("Enter 1st number: ");
                    int e = in.nextInt();
                    in.nextLine();
                    System.out.print("Enter 2nd number: ");
                    int f = in.nextInt();
                    in.nextLine();
                    System.out.println(multiply(e,f));
                    break;

                case 5:
                    System.out.print("Enter 1st number: ");
                    int g = in.nextInt();
                    in.nextLine();
                    System.out.println(sqrt(g));
                    break;

                case 6:
                    System.out.println("Enter the number");
                    int h = in.nextInt();
                    in.nextLine();
                    System.out.println(exp(h, 0));
                    break;

                case 7:
                    System.out.println("Available units : foot, cm, m, km");
                    System.out.println("Enter the current unit: ");
                    String current_unit = in.next();
                    in.nextLine();
                    System.out.println("Enter the value in current unit ");
                    double value = in.nextDouble();
                    in.nextLine();
                    System.out.println("Enter the required unit ");
                    String required_unit = in.nextLine();
                    unit_conversion(current_unit, value, required_unit);
                    break;

                case 8:
                    System.out.println("Enter current unit of temp: ");
                    String current = in.next();
                    in.nextLine();
                    System.out.println("Enter the desired unit: ");
                    String desired = in.nextLine();
                    System.out.println("Enter the temp: ");
                    double temp = in.nextDouble();
                    temp_conversion(current, desired, temp);
                    break;

                case 9:
                    System.exit(0);


            }
        }
    }
    public static int sum (int a, int b){
        return a + b;
    }
    public static int difference(int a, int b){
        return a -b;
    }
    public static double divide(double a, double b){
        return a /b;
    }
    public static double multiply (double a, double b){
        return a * b;
    }
    public static double sqrt(double a){
        return Math.sqrt(a);
    }
    public static double exp(double a, double b){
        if (b == 0){
            return Math.exp(a);
        }
        else {
            return Math.pow(a,b);
        }
    }
    public static void unit_conversion(String current_unit, double value, String required_unit) {
        System.out.println("DEBUG current_unit = " + current_unit);
        System.out.println(value);
        System.out.println("DEBUG required_unit = " + required_unit);

        Map<String, Double> factor = new HashMap<>();
        factor.put("m", 1.0);
        factor.put("cm", 0.01);
        factor.put("km", 1000.0);
        factor.put("foot", 0.3048);

        current_unit = current_unit.toLowerCase();
        required_unit = required_unit.toLowerCase();
        System.out.println(current_unit);

//        if (!factor.containsKey(current_unit) || !factor.containsKey(required_unit)) {
//            System.out.println("Invalid unit");
//            return;
//        }

        double valueInMeters = value * factor.get(current_unit);
        double convertedValue = valueInMeters / factor.get(required_unit);

        System.out.println( convertedValue );
    }

    public static void temp_conversion(String from, String to, double temp){
        if (to.equalsIgnoreCase("C") && from.equalsIgnoreCase("F")){
//            means the temperature given is in farenheit
                double c = (5.0/9.0) * (temp - 32);
            System.out.println("The temperature in C is: " + c);
        }
        else {
//            the temp is in celsius
            double f  = ((9.0 / 5.0) * temp) + 32;
            System.out.println("The temperature in F is: "+f);
        }
    }
}
