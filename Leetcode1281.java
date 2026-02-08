class Solution {
    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;   // last digit
            product = product * digit;
            sum = sum + digit;
            n = n / 10;           // remove last digit
        }
        return product - sum;
    }
}

public class Leetcode1281 {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int n = 234;   // test input
        int result = sol.subtractProductAndSum(n);

        System.out.println("Output: " + result);
    }
}
