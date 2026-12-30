/*
Problem: Range Addition II
Platform: LeetCode
Difficulty: Easy
Topic: Array
Problem Number: 598

Problem Statement:
You are given an m x n matrix initialized
with all zeros and an array of operations.

Each operation [a, b] increments all elements
in the rectangle from (0,0) to (a-1,b-1).

Return the number of maximum integers
in the matrix after performing all operations.

Example:
Input:
m = 3, n = 3
ops = [[2,2],[3,3]]

Output: 4

Explanation:
The common overlapping area of all operations
is 2 x 2.

Therefore, maximum elements = 2 * 2 = 4.

Approach:
1. Initially, take minRow = m and minCol = n.
2. Traverse all operations.
3. Find the minimum row and column values.
4. Multiply minRow and minCol to get the answer.

Time Complexity: O(k)
Space Complexity: O(1)

where k is the number of operations.
*/
class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        int minrow=m;
        int mincol=n;
        for(int i=0;i<ops.length;i++)
        {
            minrow=Math.min(minrow,ops[i][0]);
            mincol=Math.min(mincol,ops[i][1]);

        }
        return minrow*mincol;
    }
}
