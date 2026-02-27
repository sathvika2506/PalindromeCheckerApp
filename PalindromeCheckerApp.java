import java.util.*;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   Welcome to PalindromeChecker  ");
        System.out.println("   Version: 1.0.0");
        System.out.println("=================================");
        System.out.println();

        String word = "madam";

        checkUsingStringBuilder(word);
        checkUsingTwoPointers("radar");
        checkUsingStack("civic");
        checkUsingQueueAndStack("noon");
        checkUsingDeque("refer");

        // UC8 Linked List Method
        UseCase8PalindromeCheckerApp obj = new UseCase8PalindromeCheckerApp();
        String input = "level";
        obj.insert(input);

        if (obj.isPalindrome())
            System.out.println(input + " is a Palindrome (LinkedList Method)");
        else
            System.out.println(input + " is NOT a Palindrome (LinkedList Method)");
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

        int start = 0;
        int end = word.length() - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome)
            System.out.println(word + " is a Palindrome (Two Pointer Method)");
        else
            System.out.println(word + " is NOT a Palindrome (Two Pointer Method)");
    }

    // UC5
    public static void checkUsingStack(String word) {

        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray())
            stack.push(c);

        boolean isPalindrome = true;

        for (char c : word.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome)
            System.out.println(word + " is a Palindrome (Stack Method)");
        else
            System.out.println(word + " is NOT a Palindrome (Stack Method)");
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

        if (isPalindrome)
            System.out.println(word + " is a Palindrome (Queue & Stack Method)");
        else
            System.out.println(word + " is NOT a Palindrome (Queue & Stack Method)");
    }

    // UC7
    public static void checkUsingDeque(String word) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray())
            deque.addLast(c);

        boolean isPalindrome = true;

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome)
            System.out.println(word + " is a Palindrome (Deque Method)");
        else
            System.out.println(word + " is NOT a Palindrome (Deque Method)");
    }
}


// UC8 – Linked List Method
class UseCase8PalindromeCheckerApp {

    class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;

    void insert(String str) {
        for (int i = 0; i < str.length(); i++) {
            Node newNode = new Node(str.charAt(i));

            if (head == null) {
                head = newNode;
            } else {
                Node temp = head;
                while (temp.next != null)
                    temp = temp.next;
                temp.next = newNode;
            }
        }
    }

    Node reverse(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        return prev;
    }

    boolean isPalindrome() {

        if (head == null || head.next == null)
            return true;

        Node slow = head;
        Node fast = head;

        // Find middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // If odd length, skip middle
        if (fast != null)
            slow = slow.next;

        Node secondHalf = reverse(slow);
        Node firstHalf = head;

        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data)
                return false;

            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }
}