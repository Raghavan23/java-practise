import java.util.Arrays;
import java.util.Scanner;

class basicPractise{
    public static void main(String[] args) {
        // System.out.println("Hello");

        // int a = 2;
        // byte b = 127;
        // short s = 12;
        // long l = 258687;
        // float f = 23.08f;
        // double d = 25.67;
        // char c = 'S';
        // boolean bool = true;
        
        // // Print each variable on a new line
        // System.out.println(a);
        // System.out.println(b);
        // System.out.println(s);
        // System.out.println(l);
        // System.out.println(f);
        // System.out.println(d);
        // System.out.println(c);
        // System.out.println(bool);

        // double casting = (double) a;
        // long longing = (long) s;
        // System.out.println(casting);
        // System.out.println(longing);


        Scanner sc = new Scanner(System.in);
        // String name;
        // int age;
        // double salary;
        // boolean isMarried = true;

        // System.out.println("Enter the name:");
        // name = sc.nextLine();
        // System.out.println("Enter the age:");
        // age = sc.nextInt();
        // System.out.println("Enter the salary:");
        // salary = sc.nextDouble();
        // String marriedStatus = isMarried ? "married" : "not married";
        // System.out.println("The name is "+name+",the age is "+age+".He earns a salary of Rs."+salary+" per month. And he is "+marriedStatus+".");
        // sc.close();

        // //swap two numbers without using a temp
        // int a = 10;
        // int b = 5;
        // System.out.println("Before swapping a : "+a+" b : "+b);
        // a = a + b;
        // b = a - b;
        // a = a - b;
        // System.out.println("After swapping a : "+a+" b : "+b);

        // int x = Integer.MAX_VALUE;
        // x = x+1;
        // System.out.println(x);

        // //celsius to fahrenheit to kelvin
        // double C,F,K;
        // C = 100;
        // F = (C * 1.8)+32;
        // System.out.println("Celsius to Fahrenheit is : "+F);
        // //using 5.0 forcing double calculation !
        // C = (F - 32) * (5.0/9);
        // K = C + 273.15;
        // System.out.println("Celsius to Fahrenheit to Kelvin is : "+K);


        // //Read a string, print first & last characters, UpperLower case versions
        // String name = "henry peterson";
        // System.out.println(name.length());
        // System.out.println("First Character : "+name.charAt(0)+" Last Character : "+name.charAt(name.length()-1));

        // //Formatting names in String to Title Case
        // String[] words = name.split(" ");
        // int lastIndex = words.length-1;

        // String firstWord = words[0];
        // words[0] = firstWord.substring(0, 1).toUpperCase() + firstWord.substring(1);

        // String lastWord = words[lastIndex];
        // words[lastIndex] = lastWord.substring(0, 1).toUpperCase() + lastWord.substring(1);

        // String formattedName = String.join(" ", words);

        // System.out.println("Original Name : "+name);
        // System.out.println("Formatted Name : "+formattedName);

        // //Mixed case names
        // String mixedCaseName = "hENry peTERson";
        // String properName = mixedCaseName.toLowerCase();
        // String[] words1 = properName.split(" ");
        // StringBuilder titleCaseName = new StringBuilder();

        // for(String word1 : words1){
        //     if(word1.length()>0){
        //         String capitalizedWord = word1.substring(0, 1).toUpperCase() + word1.substring(1);
        //         titleCaseName.append(capitalizedWord).append(" ");
        //     }
        // }
        // System.out.println("Mixed Case Name : "+mixedCaseName);
        // System.out.println("Title Case Name : "+titleCaseName);


        // //To check if 2 strings are equal using equals() & ==

        // String name1 = "dave";
        // String name2 = new String("dave");
        // System.out.println(name1 == name2);
        // System.out.println(name1.equals(name2));

        // //Reverse a string without using stringbuilder
        // String original = "mango";
        // String reversed = "";
        // for(int i = original.length()-1 ; i >= 0 ; i--){
        //     reversed += original.charAt(i);
        // }
        // System.out.println("Original String = "+original);
        // System.out.println("Reversed String = "+reversed);

        // //To count vowels and consonants in a string
        // String fruit = "apple";
        // String charVowels = "aeiou";
        // int countVowel = 0;
        // int countConsonant = 0;

        // for(int i = 0; i < fruit.length(); i++){
        //     char currentChar = fruit.charAt(i);
        //     if (charVowels.indexOf(currentChar) != -1) {
        //         countVowel++;
        //     } else {
        //         countConsonant++;
        //     }
        // }
        // System.out.println("String: " + fruit);
        // System.out.println("Vowel Count: " + countVowel);
        // System.out.println("Consonant Count: " + countConsonant);

        // //Check if a string is a palindrome (ignore spaces & case).
        // String palindrome = "  malayalam    ";
        // String formattedPalindrome = palindrome.toLowerCase().trim();
        // String reversedString = "";
        // for (int i = formattedPalindrome.length()-1; i >= 0; i--) {
        //     reversedString += formattedPalindrome.charAt(i);
        // }
        // if (formattedPalindrome.equals(reversedString)) {
        //     System.out.println("The given string "+reversedString+" is a palindrome");
        // } else {
        //     System.out.println("The given string "+reversedString+" is not a palindrome");
        // }

        //Find character frequency in a string & find most freq char in string

        // String str = "banana";
        // int[] counts = new int[26];
        // for (int i = 0; i < str.length(); i++) {
        //     char c = str.charAt(i);
        //     counts[c - 'a']++;
        // }
        // for(int i = 0; i < 26; i++){
        //     if (counts[i]>0) {
        //         System.out.println((char)('a' + i)+":"+counts[i]);
        //     }
        // }
        // int maxCount = 0;
        // char mostFrequent = ' ';
        // for (int i = 0; i < 26; i++) {
        //     if (counts[i] > maxCount) {
        //         maxCount = counts[i];
        //         mostFrequent = (char)('a' + i);
        //     }
        // }
        // System.out.println("Most Frequent character is "+mostFrequent);
        // System.out.println("Frequency : "+maxCount);

        //To check if two strings are anagram or not !

        // String str1 = "listen";
        // String str2 = "silent";

        // if(str1.length() != str2.length()) {
        //     System.out.println("The given strings are not anagrams");
        //     return;
        // }

        // int[] freq1 = new int[256];
        // int[] freq2 = new int[256];

        // for (int i = 0; i < str1.length(); i++) {
        //     freq1[str1.charAt(i)]++;
        //     freq2[str2.charAt(i)]++;
        // }

        // for (int i = 0; i < 256; i++) {
        //     if (freq1[i] != freq2[i]){
        //         System.out.println("The given strings are not anagrams");
        //         return;
        //     } 
        // }
        // System.out.println("The given strings are anagrams");

        //Two-Dimensional Arrays

        //int A[][] = new int[3][4];
        // int A[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        // for (int[] row : A) {
        //     System.out.println(Arrays.toString(row));
        // }
       
    }

}
