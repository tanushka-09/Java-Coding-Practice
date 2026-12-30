/*Problem: 66. Plus One
Platform: LeetCode
Difficulty: Easy
Topic: Array

Problem Statement:
You are given a large integer represented as
an integer array digits.

Increment the large integer by one and
return the resulting array of digits.

Example:
Input: digits = [1,2,3]
Output: [1,2,4]

Explanation:
123 + 1 = 124

Approach:
1. Start traversing the array from the last index.
2. If the digit is less than 9, increment it
   and return the array.
3. If the digit is 9, make it 0 and continue.
4. If all digits are 9, create a new array
   with one extra position and put 1 at index 0.

Time Complexity: O(n)
Space Complexity: O(n) in the worst case.
*/
class Solution {
    public int[] plusOne(int[] digits) {
        
        for(int i=digits.length-1;i>=0;i--)
        {
            if(digits[i]<9)
            {
                digits[i]++;
                return digits;
            }
            digits[i]=0;
        }

        int[] ans=new int[digits.length+1];
        ans[0]=1;
        return ans;
    }
}
