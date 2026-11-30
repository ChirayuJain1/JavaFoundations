import java.util.*;

public class HashSetExample {

    // static boolean hasDuplicates(ArrayList<Integer> numbers){
    //     HashSet<Integer> seen = new HashSet<>();

    //     for(int i = 0; i < numbers.size(); i++){
    //         if(seen.contains(numbers.get(i))){
    //             return true;
    //         }
    //         seen.add(numbers.get(i));
    //     }
    
    //     return false;
    // }

    static int countCommonDistinct(ArrayList<Integer> first, ArrayList<Integer> second){
        HashSet<Integer> set = new HashSet<>();
        int count = 0;

        for(int i = 0; i < first.size();i++){
            set.add(first.get(i));
        }

        for(int i = 0; i < second.size(); i++){
            if(set.contains(second.get(i))){
                count++;
                set.remove(second.get(i));
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // ArrayList<Integer> nums = new ArrayList<>();

        // //Tests For hasDuplicate
        // //Test 1: [1, 2, 3, 2]
        // nums.add(1);
        // nums.add(2);
        // nums.add(3);
        // nums.add(2);

        // System.out.println("Has Duplicate: " + hasDuplicates(nums));
        // nums.clear();

        // //Test 2: [1, 2, 3]
        // nums.add(1);
        // nums.add(2);
        // nums.add(3);

        // System.out.println("Has Duplicate: " + hasDuplicates(nums));
        // nums.clear();

        // //Test 3: [5, 5]
        // nums.add(5);
        // nums.add(5);

        // System.out.println("Has Duplicate: " + hasDuplicates(nums));
        // nums.clear();

        // //Test 4: []

        // System.out.println("Has Duplicate: " + hasDuplicates(nums));
        // nums.clear();

        // //Test 5: [-1, 0, -1]
        // nums.add(-1);
        // nums.add(0);
        // nums.add(-1);

        // System.out.println("Has Duplicate: " + hasDuplicates(nums));
        // nums.clear();

        //Tests for countCommonDistinct

        //Test 1
        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();

        //First Array List
        first.add(1);
        first.add(2);
        first.add(2);
        first.add(3);

        //Second Array List
        second.add(2);
        second.add(2);
        second.add(4);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();

        //Test 2

        //First Array List
        first.add(1);
        first.add(2);
        first.add(3);

        //Second Array List
        second.add(4);
        second.add(5);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();

        //Test 3

        //First Array List
        first.add(5);
        first.add(5);
        first.add(6);

        //Second Array List
        second.add(5);
        second.add(6);
        second.add(6);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();

        //Test 4

        //First Array List: Empty

        //Second Array List
        second.add(1);
        second.add(2);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();

        //Test 5

        //First Array List
        first.add(-1);
        first.add(0);
        first.add(-1);

        //Second Array List
        second.add(0);
        second.add(-1);
        second.add(5);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();

        //Test 6

        //First Array List
        first.add(7);

        //Second Array List
        second.add(7);

        System.out.println("Distinct Integers Count: " + countCommonDistinct(first, second));
        first.clear();
        second.clear();
    }
}
