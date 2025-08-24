
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

//        Reverse a String
//        Input: "hello" → Output: "olleh"


//        String n = in.nextLine();
//        String b = "";
//        for(int i = n.length()-1; i>=0;i--){
//            b+=n.charAt(i);
//        }
//        System.out.println(b);


//        Check Palindrome String
//        Input: "madam" → Output: true

//        String n = in.nextLine();
//
////        String b = "";
////        for(int i = n.length()-1; i>=0;i--){
////            b+=n.charAt(i);
////        }
//
//        StringBuilder b = new StringBuilder(n);
//        b.reverse();
//
//        if(n.equals(b.toString())) {
//            System.out.println("It's a Palindrome");
//        }else{
//            System.out.println("Its not a Palindrome");
//        }


//        Count Vowels and Consonants
//        Input: "openai" → Output: Vowels=4, Consonants=2

//        String a = in.nextLine();
//        String vowel = "aeiou";
//        String consonent = "bcdfghjklmnpqrstvwxyz";
//        int vowels = 0;
//        int consonant = 0;
//        for(int i = 0; i<a.length();i++){
//            if(vowel.contains(String.valueOf(a.charAt(i)).toLowerCase())){
//                vowels++;
//            }else if(consonent.contains(String.valueOf(a.charAt(i)).toLowerCase())){
//                consonant++;
//            }
//        }
//        System.out.println("Vowels= " + vowels + ", Consonants=" +consonant);


//        Remove Whitespaces
//        Input: " Java Programming " → Output: "JavaProgramming"

//        String a = in.nextLine();
//        String b = "";
//        for(int i = 0; i<a.length();i++){
//            if(!String.valueOf(a.charAt(i)).equals(" ")){
//               b+=a.charAt(i);
//            }
//        }
//        System.out.println(b);


//        Check Anagram Strings
//        Input: "listen", "silent" → Output: true

//        String a = in.nextLine();
//        String b = in.nextLine();
//        char[] achar = a.toCharArray();
//        char[] bchar = b.toCharArray();
//        String c = "";
//        String d = "";
//            Arrays.sort(achar);
//            Arrays.sort(bchar);
//        for(int i = 0; i<a.length();i++) {
//            c+=achar[i];
//        }
//        for(int i = 0; i<b.length();i++) {
//            d+=bchar[i];
//        }
//        if(c.equals(d)){
//            System.out.println(true);
//        }else{
//            System.out.println(false);
//        }

//        First Non-Repeating Character
//        Input: "swiss" → Output: 'w'

//
//        String str = in.nextLine();
//        boolean found = false;
//        for(int i = 0; i<str.length();i++){
//            boolean isRepeating = false;
//            for(int j = 0; j<str.length();j++){
//                if(i!=j && str.charAt(i) == str.charAt(j)){
//                    isRepeating=true;
//                    break;
//                }
//            }
//            if(!isRepeating) {
//                System.out.println(str.charAt(i));
//                found=true;
//                break;
//            }
//        }
//        if(!found){
//            System.out.println("no");
//        }



//        Remove Duplicate Characters
//        Input: "programming" → Output: "progamin"


//        String str = in.nextLine();
//        String b = "";
//        for(int i = 0; i<str.length();i++){
//            if(!b.contains(String.valueOf(str.charAt(i)))){
//                b+=str.charAt(i);
//            }
//        }
//        System.out.println(b);

//        Check String Rotation
//        Input: "ABCD", "CDAB" → Output: true

//            String str1 = in.nextLine();
//            String str2 = in.nextLine();
//            String newStr = str1+str1;
//            if(str1.length()==str2.length()) {
//                if (newStr.contains(str2)) {
//                    System.out.println(true);
//                } else {
//                    System.out.println(false);
//                }
//            }
//        Find All Substrings
//        Input: "abc" → Output: "a", "b", "c", "ab", "bc", "abc"

//            String str = in.nextLine();
//            ArrayList<String> arr = new ArrayList<>();
//            for(int i = 0; i<str.length();i++){
//                for(int j = i+1;j<=str.length();j++){
//                    arr.add(str.substring(i,j));
//                }
//            }
//            System.out.println(arr);
//
//        Reverse Each Word in a Sentence
//        Input: "I love Java" → Output: "I evol avaJ"

//        String str = in.nextLine();
//        String[] strArr = str.split(" ");
//        String newStr = "";
//        for(int i = 0; i<strArr.length;i++){
//            for(int j = strArr[i].length()-1;j>=0;j--){
//                newStr+=strArr[i].charAt(j);
//            }
//            newStr+=" ";
//        }
//        System.out.println(newStr);


//        Longest Substring Without Repeating Characters
//        Input: "abcabcbb" → Output: "abc" (length 3)
//        String s = in.nextLine();
//        int n = s.length();
//        int maxLen = 0;
//        String longest = "";
//
//       for(int i = 0; i<n;i++){
//           String current = "";
//           boolean[] chararr = new boolean[256];
//           for(int j = i;j<n;j++){
//               char c = s.charAt(j);
//               if(chararr[c]){
//                   break;
//               }else{
//                   chararr[c] = true;
//               }
//               current+=c;
//               if(current.length()>maxLen){
//                   maxLen=current.length();
//                   longest=current;
//               }
//           }
//       }
//        System.out.println(longest);

//
//        Longest Palindromic Substring
//        Input: "babad" → Output: "bab" or "aba"

//        String str = in.nextLine();
//
//        String longest = "";
//
//        for (int i = 0; i < str.length(); i++) {
//            for (int j = i; j < str.length(); j++) {
//                String subStr = str.substring(i, j + 1);
//
//                // check palindrome inside this loop
//                boolean isPalin = true;
//                int left = 0, right = subStr.length() - 1;
//
//                while (left < right) {
//                    if (subStr.charAt(left) != subStr.charAt(right)) {
//                        isPalin = false;
//                        break;
//                    }
//                    left++;
//                    right--;
//                }
//                if (isPalin && subStr.length() > longest.length()) {
//                    longest = subStr;
//                }
//            }
//        }
//
//        System.out.println(longest);
//
//        String Compression (Run Length Encoding)
//        Input: "aaabbccc" → Output: "a3b2c3"

//        String str = in.nextLine();
//        int count=1;
//        String result = "";
//        for (int i = 1; i <= str.length(); i++) {
//            if (i < str.length() && str.charAt(i) == str.charAt(i-1)) {
//                count++;
//            } else {
//                result += str.charAt(i-1) + String.valueOf(count);
//                count = 1;
//            }
//        }
//        System.out.println(result);

//
//        Find All Permutations of a String
//        Input: "abc" → Output: "abc", "acb", "bac", "bca", "cab", "cba"
//
//        Check if Two Strings are Isomorphic
//        (Characters in one string can be replaced to get the other).
//        Input: "egg", "add" → Output: true



//        Check Even or Odd
//        Input: 5 → Output: Odd

//        int n = in.nextInt();
//if(n%2==0){
//    System.out.println("Even");
//}else{
//    System.out.println("Odd");
//}
//
//        Find Largest of Three Numbers
//        Input: 10, 25, 15 → Output: 25

//    int n1 = in.nextInt();
//    int n2 = in.nextInt();
//    int n3 = in.nextInt();
//    if(n1>n2 && n1>n3){
//        System.out.println(n1);
//    }else if(n2>n1 && n2 >n3){
//        System.out.println(n2);
//    }
//    else if(n3>n1&& n3>n2){
//        System.out.println(n3);
//    }

//
//        Check Prime Number
//        Input: 7 → Output: Prime


//        int n1 = in.nextInt();
//        boolean prime = false;
//        for(int i = 2; i<n1;i++){
//            if(n1%i==0){
//                prime = false;
//                break;
//            }
//            else{
//                prime = true;
//            }
//        }
//        if(prime){
//            System.out.println("Prime");
//        }
//        else{
//            System.out.println("Not a Prime");
//        }


//        Reverse a Number
//        Input: 1234 → Output: 4321

//        int n = in.nextInt();
//        int new1 = 0;
//        while (n > 0){
//            int digit = n %10;
//            new1 = new1*10 + digit;
//            n = n / 10;
//        }
//        System.out.println(new1);
//
//        Check Palindrome Number
//        Input: 121 → Output: Palindrome
//

//        int n = in.nextInt();
//int n1 = n;
//        int new1 = 0;
//        while (n1 > 0) {
//            int digit = n1 % 10;
//            new1 = new1 * 10 + digit;
//            n1 = n1 / 10;
//        }
//        if(n==new1){
//            System.out.println("Palidrome");
//        }else{
//            System.out.println("Not a Palindrome");
//        }

//        Sum of Digits
//        Input: 1234 → Output: 10
//
//        int n = in.nextInt();
//        int n1 = n;
//        int new1 = 0;
//        while (n1 > 0) {
//            int digit = n1 % 10;
//            new1 = new1+digit;
//            n1 = n1 / 10;
//        }
//        System.out.println(new1);
//
//        Intermediate Level
//
//        Factorial of a Number
//        Input: 5 → Output: 120

//        int n = in.nextInt();
//int fact = 1;
//for(int i = 5; i>0;i--){
//    fact *= i;
//}
//System.out.println(fact);
//
//        Fibonacci Series up to N terms
//        Input: 5 → Output: 0 1 1 2 3

//        int n = in.nextInt();
//int n1 = 0;
//int n2 = 1;
//ArrayList<Integer> arr = new ArrayList<>();
//arr.add(n1);
//arr.add(n2);
//for(int i = 0; i<n-2;i++){
//
//    int n3 = n1+n2;
//    arr.add(n3);
//    n1 = n2;
//    n2 = n3;
//
//}
//System.out.println(arr);

//
//        Armstrong Number (Sum of cubes of digits = number)
//        Input: 153 → Output: Armstrong

//        int n = in.nextInt();
//        int n1 = n;
//        int new1 = 0;
//        String str = String.valueOf(n);
//        int len = str.length();
//        int arms = 0;
//        while (n1 > 0) {
//            int digit = n1 % 10;
//            arms += Math.pow(digit, len);
//            n1 = n1 / 10;
//        }
//        if(n == arms){
//            System.out.println("Armstrong Number");
//        }else {
//            System.out.println("Not a Armstrong Number");
//        }

//
//        Strong Number (Sum of factorial of digits = number)
//        Input: 145 → Output: Strong



//
//        Perfect Number (Sum of divisors = number)
//        Input: 28 → Output: Perfect


//
//        Check Automorphic Number (square ends with same number)
//        Input: 25 → Output: Yes (25² = 625)

        int n = in.nextInt();
        double square = Math.round(Math.pow(n,2));
        String nStr = String.valueOf(n);
        String squareStr = String.valueOf(square);
        if(squareStr.endsWith(nStr+".0")){
            System.out.println("yes");
        }else{
            System.out.println("No");
        }
//
//        Advanced Level
//
//        LCM & GCD of Two Numbers
//        Input: 12, 18 → LCM = 36, GCD = 6
//


//        Check Happy Number (sum of squares of digits ends in 1)
//        Input: 19 → Output: Happy


//
//        Nth Prime Number
//        Input: 10 → Output: 29
//
//        Count Number of Digits
//        Input: 98765 → Output: 5


//
//        Convert Decimal to Binary
//        Input: 10 → Output: 1010
//
//        Convert Binary to Decimal
//        Input: 1011 → Output: 11

    }

}