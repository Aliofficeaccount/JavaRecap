public class Exception {
    public static void main(String[] args) {
        int numenator = 10;
        int dennominator = 0;

        try {
            int result = numenator/dennominator;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cant divided by zero");;
        }finally {
            System.out.println("exception");
        }
    }
}
