import java.util.ArrayList;
import java.util.Objects;

public class ArrayListExample {

    static int sumPositiveNumbers(ArrayList<Integer> numbers){
        //To Keep the track of the sum
        int sum = 0;

        //Going through the list
        for (int i = 0; i < numbers.size(); i++){
            //checking if the number is greater then 1
            if(numbers.get(i) >= 1){
                sum += numbers.get(i);
            }
        }
        return sum;
    }

    static void removeZeros(ArrayList<Integer> numbers){
        for(int i = 0; i < numbers.size(); i++){
            if(numbers.get(i) == 0){
                numbers.remove(i);
                i--;
            }
        }
    }

    static void removeConsecutiveDuplicates(ArrayList<Integer> numbers){
        for(int i = 1; i < numbers.size(); i++){
            if (Objects.equals(numbers.get(i), numbers.get(i - 1))){
                numbers.remove(i);
                i--;
            }
        }
    }

    public static void main(String[] args) {
        ArrayList <Integer> numbers = new ArrayList<>();

        // Test 1
        numbers.add(4);
        numbers.add(-2);
        numbers.add(7);
        numbers.add(0);

        System.out.println("SUM Test 1: " + sumPositiveNumbers(numbers));
        numbers.clear();

        //Test 2
        numbers.add(-5);
        numbers.add(-4);

        System.out.println("SUM Test 2: " + sumPositiveNumbers(numbers));
        numbers.clear();

        //Test 3
        numbers.add(10);

        System.out.println("SUM Test 3: " + sumPositiveNumbers(numbers));
        numbers.clear();

        //Test 4
        System.out.println("SUM Test 4: " + sumPositiveNumbers(numbers));
        numbers.clear();

        //Tests for removeZero

        // Test 1: [0, 5, 0, 0, -2, 3, 0]
        numbers.add(0);
        numbers.add(5);
        numbers.add(0);
        numbers.add(0);
        numbers.add(-2);
        numbers.add(3);
        numbers.add(0);

        removeZeros(numbers);
        System.out.println("Remove zero Test 1: " + numbers.toString());
        numbers.clear();

        // Test 2: [0, 0]
        numbers.add(0);
        numbers.add(0);

        removeZeros(numbers);
        System.out.println("Remove zero Test 2: " + numbers.toString());
        numbers.clear();

        //Test 3: [1, 2]
        numbers.add(1);
        numbers.add(2);

        removeZeros(numbers);
        System.out.println("Remove zero Test 3: " + numbers.toString());
        numbers.clear();

        //Test 4: []

        removeZeros(numbers);
        System.out.println("Remove zero Test 4: " + numbers.toString());
        numbers.clear();

        // Tests for removeConsecutiveDuplicates
        // Test 1: [1, 1, 1, 2, 2, 3]
        numbers.add(1);
        numbers.add(1);
        numbers.add(1);
        numbers.add(2);
        numbers.add(2);
        numbers.add(3);

        removeConsecutiveDuplicates(numbers);
        System.out.println("Remove Consecutive Duplicates Test 1: " + numbers.toString());
        numbers.clear();

        // Test 2: [1, 2, 1, 2]
        numbers.add(1);
        numbers.add(2);
        numbers.add(1);
        numbers.add(2);

        removeConsecutiveDuplicates(numbers);
        System.out.println("Remove Consecutive Duplicates Test 2: " + numbers.toString());
        numbers.clear();

        // Test 3: [5, 5, 5, 5]
        numbers.add(5);
        numbers.add(5);
        numbers.add(5);
        numbers.add(5);

        removeConsecutiveDuplicates(numbers);
        System.out.println("Remove Consecutive Duplicates Test 3: " + numbers.toString());
        numbers.clear();

        // Test 4: [0, 0, -1, -1, 0]
        numbers.add(0);
        numbers.add(0);
        numbers.add(-1);
        numbers.add(-1);
        numbers.add(0);

        removeConsecutiveDuplicates(numbers);
        System.out.println("Remove Consecutive Duplicates Test 4: " + numbers.toString());
        numbers.clear();

        // Test 5: []
        removeConsecutiveDuplicates(numbers);
        System.out.println("Remove Consecutive Duplicates Test 5: " + numbers.toString());
        numbers.clear();

    }
}
