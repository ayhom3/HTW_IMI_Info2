public class recursion {
    //Recursion in programming: A method calling itself (directly or indirectly)


    // a method to return the sum of the numbers 1, 2, . . , n using recursion.
    public static int sumRe(int n) {
        if( n == 1 ) {
            return 1;
        }
        return n + sumRe(n-1);
    }


    // fibonacci

    public static int fib(int n) {
        if( n == 1 || n == 2 ) {
            return 1;
        }
        return fib(n-1) + fib(n-2);
    }

    // a recursive method to return the reverse of a String
    public static String rev(String s) {
        if(s.length() <= 1) {
            return s;
        }
        return rev (s.substring(1)) + s.charAt(0) ;
    }

    public static boolean isPalindrome(String s) {
        if(s.length() <= 1) {
            return true;
        }
        if (s.charAt(0) != s.charAt(s.length()-1)) {
            return false;
        }
        return isPalindrome(s.substring(1, s.length()-1));
    }
}
