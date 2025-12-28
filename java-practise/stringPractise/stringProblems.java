import java.util.*;

class stringProblems
{

    //1.Write a program to check if a string is a palindrome.
    public static boolean isPalindrome(String str)
    {
        int start = 0;
        int end = str.length()-1;

        while (start < end) {
            if (str.charAt(start)!=str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    //2.Find the first non-repeating character in a string.

    public static char firstNonRepeatingString(String str)
    {
        int frequency[] = new int[256];

        for (char c : str.toCharArray()) {
            frequency[c]++;
        }

        for (char c : str.toCharArray()) {
            if (frequency[c]==1) 
                return c;
        }
        return '\0';
    }

    //3.Reverse words in a given sentence while keeping their order.

    public static String reverseWords(String sentence)
    {
        String words[] = sentence.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            result.append(new StringBuilder(word).reverse().toString()).append(" ");
        }
        return result.toString().trim();
    }

    //4.Count the occurrences of a character in a string.

    public static int countOccurence(String str,char target)
    {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i)==target) 
                count++;
        }
        return count;
    }

    //TO check if two strings are anagrams

    public static boolean areAnagrams(String str1,String str2)
    {
        if (str1.length() != str2.length()) {
            return false;
        }

        int frequency1[] = new int[256];
        int frequency2[] = new int[256];

        for (int i = 0; i < str1.length(); i++) {
            frequency1[str1.charAt(i)]++;
            frequency2[str2.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (frequency1[i] != frequency2[i]) {
                return false;
            }
        }
        return true;
    }

    // 6.Find the longest substring without repeating characters

    public static int lengthOfLongestSubstring(String s)
    {
        int maxLength = 0;
        int left = 0;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length() ; right++) {
            char current = s.charAt(right);

            while (set.contains(current)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(current);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    // 7.Method to convert a Roman numeral to an integer

    public static int romanToInt(String s)
    {
        HashMap<Character,Integer> romanMap = new HashMap<>();

        romanMap.put('I',1);
        romanMap.put('V',5);
        romanMap.put('X',10);
        romanMap.put('L',50);
        romanMap.put('C',100);
        romanMap.put('D',500);
        romanMap.put('M',1000);

        int total = 0;
        int prevValue = 0;

        for (int i = s.length()-1; i>=0; i--) {
            char currentChar = s.charAt(i);
            int currentValue = romanMap.get(currentChar);

            if (currentValue<prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }

            prevValue = currentValue;
        }

        return total;
    }

    //8.Check if a string is a valid shuffle of two other strings

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        
        // //1.
        // System.out.println("Enter a new string: ");
        // String inputString = sc.nextLine();

        // if (isPalindrome(inputString)) {
        //     System.out.println(inputString+" is a palindrome");
        // } else {
        //     System.out.println(inputString+" is not a palindrome");
        // }

        // //2.System.out.println("Enter a new string: ");
        // String inputString = sc.nextLine();

        // if (isPalindrome(inputString)) {
        //     System.out.println(inputString+" is a palindrome");
        // } else {
        //     System.out.println(inputString+" is not a palindrome");
        // }
        // System.out.println("Enter a new string: ");
        // String inpuString = sc.nextLine();
        // char result = firstNonRepeatingString(inpuString);

        // if (result != 0) {
        //     System.out.println("The first non-repeating character is "+result);
        // } else {
        //     System.out.println("There is no Non-repeating characters in the string");
        // }

        // //3.
        // System.out.println("Enter a sentence: ");
        // String sentence = sc.nextLine();

        // String reversed = reverseWords(sentence);

        // System.out.println("Original sentence: "+sentence+"\n");
        // System.out.println("Reversed Sentence: "+reversed);


        // //4.
        // System.out.println("Enter a string: ");
        // String str = sc.nextLine();
        // System.out.println("Enter the target character: ");
        // char target = sc.next().charAt(0);

        // int occurences = countOccurence(str, target);

        // System.out.println("The character "+target+" appears in the string "+occurences+" times");

        //5.

        // System.out.println("Enter String1: ");
        // String str1 = sc.nextLine();
        // System.out.println("Enter String2: ");
        // String str2 = sc.nextLine();

        // if (areAnagrams(str1, str2)) {
        //     System.out.println(str1+", "+str2+" are anagarams");
        // } else {
        //     System.out.println(str1+" "+str2+" are not anagarams");
        // }

        //5.
        // String input = "abcabbcb";
        // int result = lengthOfLongestSubstring(input);
        // System.out.println("The length of the longest substring is "+result);


        //6.
        // System.out.println("Roman numeral 'III' to integer: " + romanToInt("III")); // 3
        // System.out.println("Roman numeral 'IV' to integer: " + romanToInt("IV"));   // 4
        // System.out.println("Roman numeral 'IX' to integer: " + romanToInt("IX"));   // 9
        // System.out.println("Roman numeral 'LVIII' to integer: " + romanToInt("LVIII")); // 58
        // System.out.println("Roman numeral 'MCMXCIV' to integer: " + romanToInt("MCMXCIV")); // 1994

        }
}
