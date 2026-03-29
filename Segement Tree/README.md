## What is a Segment Tree?

**The Real-World Analogy — A Corporate Org Chart for Numbers**

Imagine a company's sales report. You have 6 regional sales figures. Your CEO wants the total. A VP wants the total for their 3 regions. A manager wants their 2 regions. Instead of adding everything from scratch each time, you pre-compute and store sums at every level of the hierarchy. That's exactly a Segment Tree — a hierarchy of pre-computed answers over array ranges.

**The Core Problem it Solves**

You have an array and you need to answer many questions like:
- "What's the sum from index 2 to 5?"
- "What's the max from index 1 to 4?"
- Plus, the array values change over time.

| Approach | Query time | Update time |
|---|---|---|
| Brute force loop | O(n) | O(1) |
| Prefix sum array | O(1) | O(n) rebuild |
| **Segment Tree** | **O(log n)** | **O(log n)** |

The segment tree gives you *both* operations fast — that's the win.

---

## How it Works — Intuition First

Think of it like **binary search but for range queries**. You split the array in half, solve both halves, and combine. Every node stores the answer for its range. To answer a query, you combine only the nodes that perfectly cover your range — at most `O(log n)` of them.

**The Tree Structure:**
- Root → stores answer for the entire array
- Each node splits into two children (left half, right half)
- Leaves → store individual array elements
- A tree of size `n` needs `~4n` nodes in its internal array

---

## The Code — Segment Tree in Java

```java
class SegmentTree {
    int[] tree;
    int n;

    // Build the tree from an input array
    public SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n]; // 4x space is safe for any n
        build(arr, 0, 0, n - 1);
    }

    // node = current node index in tree[]
    // start, end = range this node covers in the original array
    private void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            // Leaf node: directly stores the array element
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            int leftChild  = 2 * node + 1;
            int rightChild = 2 * node + 2;

            build(arr, leftChild,  start, mid);
            build(arr, rightChild, mid + 1, end);

            // Internal node: combine children (here: sum)
            tree[node] = tree[leftChild] + tree[rightChild];
        }
    }

    // Query sum in range [l, r]
    public int query(int l, int r) {
        return queryHelper(0, 0, n - 1, l, r);
    }

    private int queryHelper(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            // This node's range is completely OUTSIDE the query range
            return 0; // identity for sum (use Integer.MIN_VALUE for max)
        }
        if (l <= start && end <= r) {
            // This node's range is completely INSIDE the query range
            return tree[node];
        }
        // Partial overlap: go deeper into both children
        int mid = (start + end) / 2;
        int leftSum  = queryHelper(2 * node + 1, start, mid,     l, r);
        int rightSum = queryHelper(2 * node + 2, mid + 1, end,   l, r);
        return leftSum + rightSum;
    }

    // Point update: set arr[idx] = val
    public void update(int idx, int val) {
        updateHelper(0, 0, n - 1, idx, val);
    }

    private void updateHelper(int node, int start, int end, int idx, int val) {
        if (start == end) {
            // Found the leaf — update it
            tree[node] = val;
        } else {
            int mid = (start + end) / 2;
            if (idx <= mid) {
                updateHelper(2 * node + 1, start, mid,     idx, val);
            } else {
                updateHelper(2 * node + 2, mid + 1, end,   idx, val);
            }
            // Recompute this internal node from updated children
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }
}
```

**Usage:**
```java
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        SegmentTree st = new SegmentTree(arr);

        System.out.println(st.query(1, 3)); // 3+5+7 = 15
        System.out.println(st.query(0, 5)); // full sum = 36

        st.update(1, 10);                   // arr[1] is now 10
        System.out.println(st.query(1, 3)); // 10+5+7 = 22
    }
}
```

---

## The 3 Cases in a Query — The Heart of the Algorithm

This is where most beginners get confused. When your query range `[l, r]` meets a node's range `[start, end]`, exactly one of three things happens:---

## Range Max Segment Tree (common variant)

Switching from sum to max is just one line change:

```java
// In build():
tree[node] = Math.max(tree[leftChild], tree[rightChild]);

// In query() — identity for max:
if (r < start || end < l) return Integer.MIN_VALUE;

// In queryHelper():
return Math.max(leftResult, rightResult);
```

The structure, indexing, and recursion are identical. This pattern — swap the combine function and identity value — works for min, GCD, XOR, and more.

---

## Practice Problems

### Problem 1 — Range Sum Query with Updates (LeetCode 307)

**Problem:** Given an integer array `nums`, handle multiple queries of two types: update a value, or get the sum of a range.

```java
class NumArray {
    int[] tree;
    int n;

    public NumArray(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        build(nums, 0, 0, n - 1);
    }

    private void build(int[] arr, int node, int s, int e) {
        if (s == e) { tree[node] = arr[s]; return; }
        int mid = (s + e) / 2;
        build(arr, 2*node+1, s, mid);
        build(arr, 2*node+2, mid+1, e);
        tree[node] = tree[2*node+1] + tree[2*node+2];
    }

    public void update(int index, int val) {
        update(0, 0, n-1, index, val);
    }

    private void update(int node, int s, int e, int idx, int val) {
        if (s == e) { tree[node] = val; return; }
        int mid = (s + e) / 2;
        if (idx <= mid) update(2*node+1, s, mid, idx, val);
        else            update(2*node+2, mid+1, e, idx, val);
        tree[node] = tree[2*node+1] + tree[2*node+2];
    }

    public int sumRange(int left, int right) {
        return query(0, 0, n-1, left, right);
    }

    private int query(int node, int s, int e, int l, int r) {
        if (r < s || e < l) return 0;
        if (l <= s && e <= r) return tree[node];
        int mid = (s + e) / 2;
        return query(2*node+1, s, mid, l, r)
             + query(2*node+2, mid+1, e, l, r);
    }
}
```

**Key insight:** This is the canonical segment tree problem. Master this before anything else.

---

### Problem 2 — Maximum in a Sliding Window / Range Max Query

**Problem:** Given array `nums` and queries `[l, r]`, return the maximum in each range. (Variant of LeetCode 2080 / common in contests)

```java
class RangeMaxQuery {
    int[] tree;
    int n;

    public RangeMaxQuery(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        build(nums, 0, 0, n - 1);
    }

    private void build(int[] arr, int node, int s, int e) {
        if (s == e) { tree[node] = arr[s]; return; }
        int mid = (s + e) / 2;
        build(arr, 2*node+1, s, mid);
        build(arr, 2*node+2, mid+1, e);
        tree[node] = Math.max(tree[2*node+1], tree[2*node+2]);
    }

    public int queryMax(int l, int r) {
        return query(0, 0, n-1, l, r);
    }

    private int query(int node, int s, int e, int l, int r) {
        if (r < s || e < l) return Integer.MIN_VALUE; // identity for max
        if (l <= s && e <= r) return tree[node];
        int mid = (s + e) / 2;
        return Math.max(
            query(2*node+1, s, mid,   l, r),
            query(2*node+2, mid+1, e, l, r)
        );
    }
}

// Usage:
// RangeMaxQuery rmq = new RangeMaxQuery(new int[]{1, 3, 5, 7, 9, 11});
// rmq.queryMax(1, 4)  → 9
// rmq.queryMax(0, 2)  → 5
```

**Key insight:** Only one line changes vs. the sum version — `Math.max` instead of `+` and `Integer.MIN_VALUE` as identity.

---

## Mental Model for Interviews

When you see a problem with these signals, think Segment Tree:

- "Range queries" + "point updates" → classic segment tree
- "Many queries on a static array" → maybe just prefix sums (simpler!)
- "Range updates" + "range queries" → Lazy Propagation Segment Tree (next level up)
- n ≤ 10^5 or 10^6 → O(n log n) fits comfortably

The template is always the same. What changes is only: the `combine()` function (sum, max, min, GCD…) and the identity value (0 for sum, `Integer.MIN_VALUE` for max, `Integer.MAX_VALUE` for min).