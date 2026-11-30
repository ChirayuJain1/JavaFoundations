public class ArrayStatistics {

    static int findMax(int[] numbers){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] > max){
                max = numbers[i];
            }
        }
        return max;
    }

    static int findMin(int[] numbers){
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] < min){
                min = numbers[i];
            }
        }
        return min;
    }

    static long findSum(int[] numbers){
        long sum = 0;
        for(int i = 0; i < numbers.length; i++){
            sum += numbers[i];
        }
        return sum;
    }

    static double calculateAverage(int[] numbers){
        double sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return (sum/numbers.length);
    }

    static int countAboveAverage(int[] numbers){
        double avg = calculateAverage(numbers);
        int count = 0;
        
        for (int nums : numbers){
            if(nums > avg){
                count++;
            }
        }
        return count;
    }

    static int countEven(int[] numbers){
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] % 2 == 0){
                count++;
            }
        }
        return count;
    }

    static int countOdd(int[] numbers){
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] % 2 != 0){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 7, 0, -3, 8};
        int[] numbers1 = {-8, -2, -11};
        int[] numbers2 = {5};
        int[] numbers3 = {2, 2, 2};

        System.out.println("Test Case 1: ");
        System.out.println("Maximum: " + findMax(numbers));
        System.out.println("Minimun:" + findMin(numbers));
        System.out.println("Sum: " + findSum(numbers));
        System.out.println("Avg: " + calculateAverage(numbers));
        System.out.println("AboveAverage: " + countAboveAverage(numbers));
        System.out.println("Even: " + countEven(numbers));
        System.out.println("Odd: " + countOdd(numbers));
        System.out.println();

        System.out.println("Test Case 2: ");
        System.out.println("Maximum: " + findMax(numbers1));
        System.out.println("Minimun: " + findMin(numbers1));
        System.out.println("Sum: " + findSum(numbers1));
        System.out.println("Avg: " + calculateAverage(numbers1));
        System.out.println("AboveAverage: " + countAboveAverage(numbers1));
        System.out.println("Even: " + countEven(numbers1));
        System.out.println("Odd: " + countOdd(numbers1));
        System.out.println();

        System.out.println("Test Case 3: ");
        System.out.println("Maximum: " + findMax(numbers2));
        System.out.println("Minimun: " + findMin(numbers2));
        System.out.println("Sum: " + findSum(numbers2));
        System.out.println("Avg: " + calculateAverage(numbers2));
        System.out.println("AboveAverage: " + countAboveAverage(numbers2));
        System.out.println("Even: " + countEven(numbers2));
        System.out.println("Odd: " + countOdd(numbers2));
        System.out.println();

        System.out.println("Test Case 3: ");
        System.out.println("Maximum: " + findMax(numbers3));
        System.out.println("Minimun: " + findMin(numbers3));
        System.out.println("Sum: " + findSum(numbers3));
        System.out.println("Avg: " + calculateAverage(numbers3));
        System.out.println("AboveAverage: " + countAboveAverage(numbers3));
        System.out.println("Even: " + countEven(numbers3));
        System.out.println("Odd: " + countOdd(numbers3));
    }
}
