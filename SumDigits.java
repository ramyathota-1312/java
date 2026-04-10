class SumDigits {
    public static void main(String []args) {

 if (args.length == 0) {
            System.out.println("Please provide a number.");
            return;
        }
        int num = Integer.parseInt(args[0]);
        int sum = 0;

        while(num > 0) {
            sum = sum + num % 10;
            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);
    }
}
