import java.util.Scanner;

class NonRepeatedDigitsCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        NonRepeatedDigitsCount obj = new NonRepeatedDigitsCount();
        int result = obj.countNonRepeatedDigits(n);

        System.out.println("Number of non-repeated digits: " + result);
    }

    public int countNonRepeatedDigits(int n) {
        int[] freq = new int[10];   // frequency of digits 0–9

        while (n > 0) {
            int digit = n % 10;
            freq[digit]++;
            n = n / 10;
        }

        int count = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] == 1) {
                count++;
            }
        }

        return count;
    }
}
