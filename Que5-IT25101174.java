public class Calculator {

    public static int add(int a, int b) {
        return a+b;
    }
    public static int multiply(int a, int b) {
        return a*b;
    }
    public static int square(int a) {
        return a*a
    }
    public static void main(String[] args) {
        int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int sumPart1 = add(part1, part2);
        int result1 = square(sumPart1);

        System.out.println("Result of (3 * 4 + 5 * 7)^2 is: " + result1);


        int part1 = square(add(4, 7));
        int part2 = square(add(8, 3));
        int result2 = add(part1, part2);

        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 is: " + result2);

}