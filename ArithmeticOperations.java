class ArithmeticOperations {
    public static void main(String[] args) {

        int a = 47;
        int b = 29;
        int choice = 3;

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("Your choice: " + choice);

        if (choice == 1) {
            System.out.println("Addition of given numbers is " + (a + b));
        }
        else if (choice == 2) {
            System.out.println("Subtraction of given numbers is " + (a - b));
        }
        else if (choice == 3) {
            System.out.println("Multiplication of given numbers is " + (a * b));
        }
        else if (choice == 4) {
            System.out.println("Division of given numbers is " + (a / b));
        }
        else {
            System.out.println("Invalid Choice");
        }
    }
}
