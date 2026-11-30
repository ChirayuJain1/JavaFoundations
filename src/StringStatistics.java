public class StringStatistics {
    static char[] vowels = {'a', 'e', 'i', 'o', 'u'};

    static int countVowels(String text){
        int count = 0;
        String lowercase = text.toLowerCase();

        for(int i = 0; i < text.length(); i++){
            for(int j = 0; j < vowels.length; j++){
                if(lowercase.charAt(i) == vowels[j]){
                    count++;
                }
            }
        }
        return count;
    }

    static int countVowelGroups(String text){
        int count = 0;
        String lowercase = text.toLowerCase();
        boolean previousIsVowel = false;
        
        for(int i = 0; i < text.length(); i++){
            boolean currentIsVowel = false;
            for(int j = 0; j < vowels.length; j++){
                if(lowercase.charAt(i) == vowels[j]){
                    currentIsVowel = true;
                }
            }
            if(currentIsVowel && !previousIsVowel){
                count++;
            }
            previousIsVowel = currentIsVowel;
        }
        return count;
    }

    public static void main(String[] args) {
        String text1 = "beautiful";
        String text2 = "AEIOU";
        String text3 = "banana";
        String text4 = "rhythm";
        String text5 = "";
        String text6 = "a e";

        System.out.println("Vowels: " + countVowels(text1));
        System.out.println("Vowels Group: " + countVowelGroups(text1));

        System.out.println("Vowels: " + countVowels(text2));
        System.out.println("Vowels Group: " + countVowelGroups(text1));

        System.out.println("Vowels: " + countVowels(text3));
        System.out.println("Vowels Group: " + countVowelGroups(text1));

        System.out.println("Vowels: " + countVowels(text4));
        System.out.println("Vowels Group: " + countVowelGroups(text1));

        System.out.println("Vowels: " + countVowels(text5));
        System.out.println("Vowels Group: " + countVowelGroups(text1));

        System.out.println("Vowels: " + countVowels(text6));
        System.out.println("Vowels Group: " + countVowelGroups(text6));


    }
}
