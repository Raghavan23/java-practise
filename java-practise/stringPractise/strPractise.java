class strPractise{

    public static void countVowels(String str){
        str = str.toLowerCase();
        int countVowels = 0,countConsonants = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >='a' && ch <='z') {
                if ("aeiou".indexOf(ch) != -1) {
                    countVowels++;
                } else {
                    countConsonants++;
                }
            }
        }
        System.out.println("Vowels: "+countVowels);
        System.out.println("Consonants: "+countConsonants);
    }

    public static boolean checkPalindrome(String str){
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        return str.equals(sb.toString());
    }

    public static String reverseString(String str){
        String reversed = "";
        for (int i = str.length()-1 ; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public static void CharFreq(String str){
        int counts[] = new int[26];
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                counts[ch - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (counts[i]>0) {
                System.out.println((char)(i+'a')+":"+counts[i]);
            }
        }
    }

    public static boolean checkAnagrams(String str1,String str2){

        if(str1.length() != str2.length()) return false;

        int freq1[] = new int[256];
        int freq2[] = new int[256];

        for (int i = 0; i < str1.length(); i++) {
            freq1[str1.charAt(i)]++;
            freq2[str2.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }



    
    public static void main(String[] args) {
        
        //1.count vowels in a string
        //input - "Hello world" ; output = vowels:3,consonants:7

        //countVowels("Hello world");

        //2.Check Palindrome string
        //input = "madam" output = true

        //System.out.println(checkPalindrome("mada"));

        //3.Reverse a string without using inbuilt methods
        //input : java , output : avaj

        //System.out.println(reverseString("java"));

        //4.Count frequency of each character
        //input - "banana" , output : b : 1, a : 3, n : 2

        //CharFreq("banana");

        //5.Check Anagarams
        //input - "listen","silent" output - true
        
        //System.out.println(checkAnagrams("listen", "silent"));
    }
}