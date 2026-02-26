import java.util.*;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   Welcome to PalindromeChecker  ");
        System.out.println("   Version: 1.0.0");
        System.out.println("=================================");
        System.out.println();

        String word = "madam";

        // UC2 & UC3 – Using StringBuilder reverse()
        checkUsingStringBuilder(word);

        // UC4 – Using Two Pointer Technique
        checkUsingTwoPointers("radar");

        // UC5 – Using Stack
        checkUsingStack("civic");

        // UC6 – Using Queue and Stack
        checkUsingQueueAndStack("noon");

        // UC7 – Using Deque
        checkUsingDeque("refer");
    }

    // UC2 & UC3
    public static void checkUsingStringBuilder(String word) {
        if (word.equals(new StringBuilder(word).reverse().toString())) {
            System.out.println(word + " is a Palindrome (StringBuilder Method)");
        } else {
            System.out.println(word + " is NOT a Palindrome (StringBuilder Method)");
        }
    }

    // UC4
    public static void checkUsingTwoPointers(String word) {

        char[] chars = word.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome (Two Pointer Method)");
        } else {
            System.out.println(word + " is NOT a Palindrome (Two Pointer Method)");
        }
    }

    // UC5
    public static void checkUsingStack(String word) {

        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        boolean isPalindrome = true;

        for (char c : word.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome (Stack Method)");
        } else {
            System.out.println(word + " is NOT a Palindrome (Stack Method)");
        }
    }

    // UC6
    public static void checkUsingQueueAndStack(String word) {

        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }

        boolean isPalindrome = true;

        while (!queue.isEmpty()) {
            if (!queue.remove().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome (Queue & Stack Method)");
        } else {
            System.out.println(word + " is NOT a Palindrome (Queue & Stack Method)");
        }
    }

    // UC7
    public static void checkUsingDeque(String word) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque.addLast(c);
        }

        boolean isPalindrome = true;

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome (Deque Method)");
        } else {
            System.out.println(word + " is NOT a Palindrome (Deque Method)");
        }
    }
}