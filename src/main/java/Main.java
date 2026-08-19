public class Main {

    public static boolean isEven(int number) {
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        for (int number : numbers) {
            if (isEven(number)) {
                System.out.println(number + " la so chan");
            } else {
                System.out.println(number + " la so le");
            }
        }
    }
}