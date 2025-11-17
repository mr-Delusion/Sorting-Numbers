public class SortArray {
    public static void main(String[] args) {

        // Hardcoded array
        int[] numbers = { 45, 12, 78, 3, 19, 56 };

        // ASCENDING ORDER SORT
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[i]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        System.out.println("Array in Ascending Order:");
        for (int n : numbers) {
            System.out.print(n + " ");
        }

        // DESCENDING ORDER SORT
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] > numbers[i]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        System.out.println("\n\nArray in Descending Order:");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
    }
}
