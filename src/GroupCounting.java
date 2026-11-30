

public class GroupCounting {
    static char[] nums = {'0','1','2','3','4','5','6','7','8','9'};

    static int countDigitGroups(String text){
        int groupCount = 0;
        boolean isPreviousNumber = false;

        for(int i = 0; i < text.length(); i++){
            boolean isCurrentNumber = false;
            for(int j = 0; j < nums.length; j++){
                if(text.charAt(i) == nums[j]){
                    isCurrentNumber = true;
                }
            }
            if(isCurrentNumber && !isPreviousNumber){
                groupCount++;
            }
            isPreviousNumber = isCurrentNumber;
        }
        return groupCount;
    }

    static int countUppercaseGroups(String text){
        int count = 0;
        boolean isPreviousUpperCase = false;

        for(int i = 0; i < text.length(); i++){
            boolean isCurrentUpperCase = false;
            if(text.charAt(i) >= 'A' && text.charAt(i) <= 'Z'){
                isCurrentUpperCase = true;
            }
            if(isCurrentUpperCase && !isPreviousUpperCase){
                count++;
            }
            isPreviousUpperCase = isCurrentUpperCase;
        }

        return count;
    }

    static int countRepeatedGroups(String text){
        int count = 0;

        for(int i = 1; i < text.length(); i++){
            if(i >= 2 && text.charAt(i) == text.charAt(i-1) && text.charAt(i) != text.charAt(i - 2)){
                count++;
            }
            else if(i < 2 && text.charAt(i) == text.charAt(i - 1)){
                count++;
            }
            
        }
        return count;
    }

    static int countExactlyTwoGroups(String text){
        int count = 0;
        int groupLength = 1;

        for(int i = 1; i < text.length(); i++){
            if(text.charAt(i) == text.charAt(i - 1)){
                groupLength++;
            }
            else{
                if(groupLength == 2){
                    count++;
                }
                groupLength = 1;
            }

            //For the elements at the end on an String
            if(i == text.length() - 1 && groupLength == 2){
                count++;
            }
        }
        return count;
    }

    static int longestGroupLength(String text){
        
        if(text.length() < 1){
            return 0;
        }

        int count = 1;
        int maxLength = 1;

        for(int i = 1; i < text.length(); i++){
            if(text.charAt(i) == text.charAt(i - 1)){
                count++;
            }
            else{
                count = 1;
            }

            if(maxLength < count){
                maxLength = count;
            }
        }
        
        return maxLength;
    }

    public static void main(String[] args) {

        String text = "abc123def45";
        String text1 = "007";
        String text2 = "a1b2c3";
        String text3 = "hello";
        String text4 = "";
        String text5 = "12-34";


        System.out.println("Group Count: " + countDigitGroups(text));
        System.out.println("Group Count: " + countDigitGroups(text1));
        System.out.println("Group Count: " + countDigitGroups(text2));
        System.out.println("Group Count: " + countDigitGroups(text3));
        System.out.println("Group Count: " + countDigitGroups(text4));
        System.out.println("Group Count: " + countDigitGroups(text5));
        System.out.println();

        // //Tests for static int countUppercaseGroups(String text)
        String testString = "ABcDE";
        String testString1 = "ABC";
        String testString2 = "abc";
        String testString3 = "A1BC";
        String testString4 = "";
        String testString5 = "aBB__CCd";

        System.out.println("Test for countUppercaseGroups method: ");
        System.out.println("Group Count: " + countUppercaseGroups(testString));
        System.out.println("Group Count: " + countUppercaseGroups(testString1));
        System.out.println("Group Count: " + countUppercaseGroups(testString2));
        System.out.println("Group Count: " + countUppercaseGroups(testString3));
        System.out.println("Group Count: " + countUppercaseGroups(testString4));
        System.out.println("Group Count: " + countUppercaseGroups(testString5));
        System.out.println();

        // //Tests for countRepeatedGroups(String text)
        String t1 = "aabbcccaa";
        String t2 = "aaaa";
        String t3 = "abc";
        String t4 = "aabbaa";
        String t5 = "AaA";
        String t6 = "";
        String t7 = "a";

        System.out.println("Test for countRepeatedGroups method: ");
        System.out.println("Group Count: " + countRepeatedGroups(t1));
        System.out.println("Group Count: " + countRepeatedGroups(t2));
        System.out.println("Group Count: " + countRepeatedGroups(t3));
        System.out.println("Group Count: " + countRepeatedGroups(t4));
        System.out.println("Group Count: " + countRepeatedGroups(t5));
        System.out.println("Group Count: " + countRepeatedGroups(t6));
        System.out.println("Group Count: " + countRepeatedGroups(t7));
        System.out.println();

        // //Tests for countExactlyTwoGroups(String text)
        String ts1 = "aabbcccaa";
        String ts2 = "aaaa";
        String ts3 = "abb";
        String ts4 = "aaAA";
        String ts5 = "abc";
        String ts6 = "";

        System.out.println("Test for countExactlyTwoGroups method: ");
        System.out.println("Group Count: " + countExactlyTwoGroups(ts1));
        System.out.println("Group Count: " + countExactlyTwoGroups(ts2));
        System.out.println("Group Count: " + countExactlyTwoGroups(ts3));
        System.out.println("Group Count: " + countExactlyTwoGroups(ts4));
        System.out.println("Group Count: " + countExactlyTwoGroups(ts5));
        System.out.println("Group Count: " + countExactlyTwoGroups(ts6));
        System.out.println();

        //Tests of longestGroupLength(String text)
        String s1 = "aaabbccccd";
        String s2 = "abc";
        String s3 = "aaaa";
        String s4 = "AaaA";
        String s5 = "bbCCddd";
        String s6 = "";

        System.out.println("Test results for longestGroupLength method: ");
        System.out.println("Longest sequence: " + longestGroupLength(s1));
        System.out.println("Longest sequence: " + longestGroupLength(s2));
        System.out.println("Longest sequence: " + longestGroupLength(s3));
        System.out.println("Longest sequence: " + longestGroupLength(s4));
        System.out.println("Longest sequence: " + longestGroupLength(s5));
        System.out.println("Longest sequence: " + longestGroupLength(s6));
        System.out.println();

        
    }
}
