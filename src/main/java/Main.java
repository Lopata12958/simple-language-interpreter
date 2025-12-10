public class Main {
    public static void main(String[] args) {
        String source = """
            # Пример языка
            var x = 10;
            if (x > 5) {
                print("x больше 5");
            }

            def fact(n) {
                if (n <= 1) {
                    return 1;
                }
                return n * fact(n - 1);
            }

            print("fact(5) = " + fact(5));
        """;

        Interpreter interpreter = new Interpreter();
        interpreter.run(source);
    }
}
