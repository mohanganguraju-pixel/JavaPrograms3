import java.util.Scanner;

class UniqueDigitsCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        UniqueDigitsCount obj = new UniqueDigitsCount();
        int result = obj.countUniqueDigits(n);

        System.out.println("Unique digits count: " + result);
    }

    public int countUniqueDigits(int n) {
        boolean[] seen = new boolean[10]; // digits 0–9
        int count = 0;

        while (n > 0) {
            int digit = n % 10;

            if (!seen[digit]) {
                seen[digit] = true;
                count++;
            }

            n = n / 10;
        }

        return count;
    }
}
