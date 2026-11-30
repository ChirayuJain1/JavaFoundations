import java.util.ArrayList;
import java.util.HashMap;

public class HashMapExample {

    static HashMap<Integer, Integer> countFrequencies(ArrayList<Integer> numbers){
        HashMap<Integer, Integer> count = new HashMap<>();

        for(int i = 0; i < numbers.size(); i++){
            if(count.containsKey(numbers.get(i))){
                count.put(numbers.get(i), count.get(numbers.get(i)) + 1);
            }
            else{
                count.put(numbers.get(i), 1);
            }
        }
        return count;
    }

    static int countSingleOccurrences(ArrayList<Integer> numbers){
        int countOccurrence = 0;
        HashMap<Integer, Integer> count = new HashMap<>();

        for(int i = 0; i < numbers.size(); i++){
            if(count.containsKey(numbers.get(i))){
                count.put(numbers.get(i), count.get(numbers.get(i)) + 1);
            }
            else{
                count.put(numbers.get(i), 1);
            }
        }

        for (Integer value : count.values()) {
            if(value == 1){
                countOccurrence++;
            }
        }

        return countOccurrence;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        //Test Count Frequency
        //Test 1: [2, 3, 2, 2, 3]
        nums.add(2);
        nums.add(3);
        nums.add(2);
        nums.add(2);
        nums.add(3);

        System.out.println(countFrequencies(nums));
        nums.clear();

        //Test 2: [5, 5, 5]
        nums.add(5);
        nums.add(5);
        nums.add(5);

        System.out.println(countFrequencies(nums));
        nums.clear();

        //Test 3: [-1, 0, -1]
        nums.add(-1);
        nums.add(0);
        nums.add(-1);

        System.out.println(countFrequencies(nums));
        nums.clear();

        //Test 4: []
        System.out.println(countFrequencies(nums));
        nums.clear();

        //Test Count Single Occurrences
        //Test 1: [2, 3, 2, 2, 3, 4]
        nums.add(2);
        nums.add(3);
        nums.add(2);
        nums.add(2);
        nums.add(3);
        nums.add(4);

        System.out.println("Count: " + countSingleOccurrences(nums));
        nums.clear();

        //Test 2: [5, 5, 5]
        nums.add(5);
        nums.add(5);
        nums.add(5);

        System.out.println("Count: " + countSingleOccurrences(nums));
        nums.clear();

        //Test 3: [-1, 0, -1, 2, 2, 7]
        nums.add(-1);
        nums.add(0);
        nums.add(-1);
        nums.add(2);
        nums.add(2);
        nums.add(7);

        System.out.println("Count: " + countSingleOccurrences(nums));
        nums.clear();

        //Test 5: [1, 2, 3]
        nums.add(1);
        nums.add(2);
        nums.add(3);

        System.out.println("Count: " + countSingleOccurrences(nums));
        nums.clear();

        //Test 4: []
        System.out.println("Count: " + countSingleOccurrences(nums));
        nums.clear();
    }
}
