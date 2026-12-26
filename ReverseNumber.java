class ReverseNumber {
    public static void main(String[] args) {
        int num = 6945;
        int reverse = 0;
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }
        System.out.println("Original Number: " + num);
        System.out.println("Reversed Number: " + reverse);
    }
}
