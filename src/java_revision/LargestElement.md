# Problem Name

## Problem Information

- Platform : Self Practice
- Difficulty : Easy
- Topic : Arrays
- Problem Link : N/A
- Date Solved : 13 Dec 2026 

## Problem Statement

Given a non-empty integer array, find and return
the largest element without sorting the array
## Examples

### Example 1

- Input : [12,45,7,89,23]
- Output : 89
- Explanation : 89 is the largest element in the array 

## Constraints
-The array must contain at least one element.
-Elements can be postitive, negative or zero
-Duplicate elements are allowed.
## Approach
- Use a variable called 'large' to store the largest element found so fr.
- Traverse the array and compare each element with 'large' If the current element is greater, update 'large'.
- Return 'large' after completing traversal
## Algorithm

1. Initialize 'large' with the first array element
2. Start traversing the array from index 1
3. compare the current element with 'large'.
4. If the current elements are checked.
5. Return 'large'.

## Java Solution

[View Java Implementation](LargestElement.java)

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

### Explanation

- Time: We traverse the array once to find the largest element
- Space:We use a constant amount of extra memory, regardless of the array size.

## Edge Cases

| Input        | Expected Output | Reason                 |
|--------------|-----------------|------------------------|
| [5]          | 5               | Single element         |
| [-12,-45,-7] | -7              | All negative elements  |
| [7,7,7]      | 7               | All elements are equal |
| [0,0,0]      | 0               | All elements are zero  |
| [9.5,2]      | 9               | Descending order       |



