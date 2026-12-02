## Objective

Welcome to the last day! Today, we're discussing bitwise operations. Check out the Tutorial tab for learning materials and an instructional video!

## Task

Given set **S = {1, 2, 3, ..., N}**. Find two integers, **A** and **B** (where **A < B**), from set **S** such that the value of **A & B** is the maximum possible and also less than a given integer, **K**. In this case, **&** represents the bitwise AND operator.

## Function Description

Complete the _bitwiseAnd_ function in the editor below.

_bitwiseAnd_ has the following parameter(s):

- _int N_: the maximum integer to consider
- _int K_: the limit of the result, inclusive

**Returns**

- _int_: the maximum value of **A & B** within the limit.

## Input Format

The first line contains an integer, **T**, the number of test cases.
Each of the **T** subsequent lines defines a test case as **2** space-separated integers, **N** and **K**, respectively.

## Constraints

- 1 <= T <= 10^3
- 2 <= N <= 10^3
- 2 <= K <= N

## Sample Input

```
3
5 2
8 5
2 2
```

## Sample Output

```
1
4
0
```

## Explanation

**N = 5, K = 2**: we compute **A & B** for every pair **A < B** in **{1, 2, 3, 4, 5}**. The maximum value that is less than **K = 2** is **1**.
**N = 8, K = 5**: the maximum value of **A & B** that is less than **K = 5** is **4**.
**N = 2, K = 2**: the only pair is **(1, 2)**, and **1 & 2 = 0**, so we print **0**.
