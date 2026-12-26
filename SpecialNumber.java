
class SpecialNumber {
    public static void main(String[] args) {
        int num = 135;
        int temp = num;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        System.out.println("Sum of digits = " + sum);

        if (sum % 2 == 0) {
            System.out.println(num + " is a Special Number");
        }
        else {
            System.out.println(num + " is Not a Special Number");
        }
    }
}
