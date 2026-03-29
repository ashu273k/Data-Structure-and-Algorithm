class SegmentTree {
    int[] tree;
    int[] arr;

    // Builidng the tree from an input array
    public SegmentTree(int[] arr) {
        this.arr = arr;
        int n = arr.length;
        tree = new int[4 * n];  // 4x space is safe for any n (approximation) case n = 5 now calculate
        build(1, 0, n -1);
    }

    // node = current node index in tree[]
    // start, end = range this node covers in the original array
    private void build( int node, int start, int end) {
        if (start == end) {
            // Leaf node: directly stores the array element
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            int leftChild = 2 * node;
            int rightChild = 2 * node + 1;

            build( leftChild, start, mid);
            build(rightChild, mid+1, end);

            // Internal node: combine children (here: sum)
            tree[node] = Math.max(tree[leftChild],tree[rightChild]);
        }
    }

    public int query(int l, int r) {
        return queryHelper(1, 0, arr.length-1, l, r);
    }

    private int queryHelper(int node, int s, int e, int l, int r) {
        if (e < l || r  < s) {
            return Integer.MIN_VALUE;
        }

        if (s == e) {
            return tree[node];
        } else if (l <= s && e <= r) {
            return tree[node];
        } else {
            int mid = (s + e)/2;
            int leftChild = queryHelper(node*2, s, mid, l, r);
            int rightChild = queryHelper(node*2 + 1, mid +1, e, l, r);
            return Math.max(leftChild, rightChild);
        }
    }
}