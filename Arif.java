import java.util.*;

// Valid parenthesis code
public class Arif {
    public static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if (s.isEmpty()) {
                    return false;
                }
                if ((s.peek() == '(' && ch == ')') || (s.peek() == '{' && ch == '}')
                        || (s.peek() == '[' && ch == ']')) {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if (s.isEmpty()) {
            return true;
        } else {
            return false;
        }

    }

    public static void main(String[] args) {
        String str = "({[])})";
        System.out.println(isValid(str));

    }
}

// Duplicate Parenthesis
class Arif {
    public static boolean duplicateparenthesis(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == ')') {
                int count = 0;
                while (s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if (count < 1) {
                    return true;
                } else {
                    s.pop();
                }
            } else {
                s.push(ch);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "(((a+b)))"; // true
        System.out.println(duplicateparenthesis(str));
    }
}

// Max Area in Histogram ----- **** -----
class Arif{
    public static void maxArea(int arr[]){
        int maxArea = 0;
        int nsr [] = new int[arr.length];
        int nsl[] = new int[arr.length];
        Stack<Integer> s = new Stack<>();
        for(int i = arr.length;i>=0;i--){
            while(!isEmpty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(isEmpty()){
                nsr[i] = arr.length;
            }else{
                nsr[i] = s.peek();
            }
            s.push(i);
        }
        s = new Stack<>();
        for(int i = 0;i<=arr.length;i++){
            while(!isEmpty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i] = s.peek();
            }
            s.push(i);
        }
        for(int i=0;i<arr.length;i++){
            int height = arr[i];
            int width = nsr[i] - nsl[i] -1;
            int currArea = height*width;
            maxArea = Math.Max(currArea,maxArea);
        }
        System.out.println("The max area is " + maxArea);
    }

    public static void main(String args[]){
        int arr [] ={2,1,5,6,2,3};
    }
}












// practice questions
// 1. Palindrome Linked List We have a singly linkedlist of characters,write a
// function that returns true
// if the givenl ist is a palindrome, else false.
// Input: A->B->C->B->A Output: Yes It is Palindrome
import java.util.Stack;

class Solution {
    public static void main(String[] args) {
        // Creating the linked list: 1 -> 2 -> 3 -> 4 -> 3 -> 2 -> 1
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(3);
        Node six = new Node(2);
        Node seven = new Node(1);

        one.ptr = two;
        two.ptr = three;
        three.ptr = four;
        four.ptr = five;
        five.ptr = six;
        six.ptr = seven;

        boolean condition = isPalindrome(one);
        System.out.println("Palindrome: " + condition);  // Output: Palindrome: true
    }

    static boolean isPalindrome(Node head) {
        Node slow = head;
        Stack<Integer> stack = new Stack<>();

        // Push all elements onto the stack
        while (slow != null) {
            stack.push(slow.data);
            slow = slow.ptr;
        }

        // Compare each node with the top of the stack
        while (head != null) {
            int top = stack.pop();
            if (head.data != top) {
                return false;  // Mismatch found
            }
            head = head.ptr;
        }

        return true;  // All matched
    }
}

class Node {
    int data;
    Node ptr;

    Node(int d) {
        data = d;
        ptr = null;
    }
}


// Question 2 :Simplify Path We have an absolute path for a
// file(Unix-style),simplify it.
// Note that absolute path always begin with ‘/’(rootdirectory),a dot in path
// represent currentdirectory and double dot represents
// parent directory.
// Sample Input 1: /apnacollege/Sample Output 1: /apnacollegeSample Input 1:
// /a/..Sample Output 1: /
import java.util.Stack;

class Solution {
    public static void main(String[] args) {
        String str = "/a/./b/../../c/";
        String res = simplify(str);
        System.out.println(res);  // Output: /c
    }

    static String simplify(String path) {
        Stack<String> stack = new Stack<>();
        int length = path.length();

        for (int i = 0; i < length; ) {
            // Skip multiple slashes
            while (i < length && path.charAt(i) == '/') {
                i++;
            }

            // Collect directory name
            String dir = "";
            while (i < length && path.charAt(i) != '/') {
                dir += path.charAt(i);
                i++;
            }

            // Process directory component
            if (dir.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop(); // Go one level up
                }
            } else if (!dir.equals("") && !dir.equals(".")) {
                stack.push(dir); // Valid directory
            }
        }

        // Construct the simplified path
        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder result = new StringBuilder();
        for (String dir : stack) {
            result.append("/").append(dir);
        }

        return result.toString();
    }
}


// Question 3 :Decode a string We have an encoded strings and the task is to
// decode it.The pattern in which the strings are
// encoded is as follows.Sample Input 1: 2[cv]Sample Output 1: cvcv
// Sample Input 2: 3[b2[v]] Sample Output 2: bvvbvvbvv
import java.util.Stack;

class Solution {
    static String decode(String str) {
        Stack<Integer> integerStack = new Stack<>();
        Stack<Character> stringStack = new Stack<>();
        String temp = "", result = "";

        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            // If character is a digit, calculate the full number
            if (Character.isDigit(str.charAt(i))) {
                while (Character.isDigit(str.charAt(i))) {
                    count = count * 10 + str.charAt(i) - '0';
                    i++;
                }
                i--; // Step back to handle non-digit after loop
                integerStack.push(count);
            }

            // If closing bracket, pop until opening bracket
            else if (str.charAt(i) == ']') {
                temp = "";
                count = 0;

                if (!integerStack.isEmpty()) {
                    count = integerStack.pop();
                }

                // Build the string inside the brackets
                while (!stringStack.isEmpty() && stringStack.peek() != '[') {
                    temp = stringStack.pop() + temp;
                }

                // Remove the '[' from stack
                if (!stringStack.isEmpty() && stringStack.peek() == '[') {
                    stringStack.pop();
                }

                // Repeat the string 'count' times and push back to stack
                result = temp.repeat(count);
                for (int j = 0; j < result.length(); j++) {
                    stringStack.push(result.charAt(j));
                }

                result = "";
            }

            // If opening bracket
            else if (str.charAt(i) == '[') {
                // Handle case when '[' has no number before it (assume count = 1)
                if (i == 0 || !Character.isDigit(str.charAt(i - 1))) {
                    integerStack.push(1);
                }
                stringStack.push(str.charAt(i));
            }

            // Normal characters
            else {
                stringStack.push(str.charAt(i));
            }
        }

        // Build final result from the stack
        while (!stringStack.isEmpty()) {
            result = stringStack.pop() + result;
        }

        return result;
    }

    public static void main(String[] args) {
        String str = "3[b2[ca]]";
        System.out.println(decode(str));  // Output: bcacabcacabcaca
    }
}


// Question 4 :
// Trapping Rain Water We have an array of Nnon-negative integers
// arr[]representing an elevation map where the width of each
// bar is 1, compute how much water it is able to trap after raining.Note:We
// have already solved this Question using
// Arrays but you have to now solve this using a Stack
// Sample Input 1:[7 0 4 2 5 0 6 4 0 6]Sample Output 1: 25
import java.util.Stack;

class Solution {
    public static int maxWater(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int n = height.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            // While the current height is greater than the height at the top of the stack
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int top = stack.pop();  // The index of the last bar
                if (stack.isEmpty()) {
                    break;  // No left boundary to trap water
                }

                int distance = i - stack.peek() - 1;  // Width of the container
                int minHeight = Math.min(height[stack.peek()], height[i]) - height[top];

                if (minHeight > 0) {
                    ans += distance * minHeight;  // Volume of water trapped
                }
            }

            stack.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        System.out.print(maxWater(arr));  // Output: 6
    }
}
