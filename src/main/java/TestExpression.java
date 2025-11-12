public class TestExpression {
    public static void main(String[] args) {
        // Ví dụ biểu thức: (10 + 2 * (5 - 3))
        Expression e = new Addition(
                new Numeral(10),
                new Multiplication(
                        new Numeral(2),
                        new Subtraction(new Numeral(5),
                                new Numeral(3)
                        )
                )
        );

        System.out.println("Biểu thức: " + e.toString());
        System.out.println("Giá trị: " + e.evaluate());
    }
}