import java.util.Scanner;

class AllDigitsCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        AllDigitsCount obj = new AllDigitsCount();
        int result = obj.countDigits(n);

        System.out.println("Number of digits: " + result);
    }

    public int countDigits(int n) {
        int count = 0;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        return count;
    }
}
