package topics.datastructures.disjointsets;

/**
 * <h2>Disjoint Sets (Union-Find)</h2>
 * <p>
 * Groups of elements that merge. Each group is a tree in which every node only knows its
 * parent, and the root is the representative of the group.
 * </p>
 * <h3>Complexity</h3>
 * <ul>
 * <li>With union by size and path compression, a sequence of operations costs almost <code>O(1)</code> per operation.</li>
 * <li>Space: <code>O(n)</code>.</li>
 * </ul>
 *
 * @author vicegd
 * @see <a href="https://learnalgorithms.dev/concepts/before-you-start/disjoint-sets">Lesson at learnalgorithms.dev</a>
 */
public class UnionFind {

    private final int[] parent;
    private final int[] size;
    private int groups;

    /**
     * Creates n groups of one element, numbered from 0 to n - 1.
     *
     * @param n number of elements
     */
    public UnionFind(int n) {
        parent = new int[n];
        size = new int[n];
        groups = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i;    // each element, alone in its group
            size[i] = 1;
        }
    }

    /**
     * Returns the representative of a group.
     *
     * @param a any element of the group
     * @return the representative
     */
    public int find(int a) {
        while (parent[a] != a) {
            parent[a] = parent[parent[a]];    // closer to the root
            a = parent[a];
        }
        return a;
    }

    /**
     * Merges two groups; the smaller one hangs from the larger one.
     *
     * @param a element of the first group
     * @param b element of the second group
     * @return <code>false</code> if they were already in the same group
     */
    public boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) return false;
        if (size[rootA] < size[rootB]) {
            int t = rootA;
            rootA = rootB;
            rootB = t;
        }
        parent[rootB] = rootA;
        size[rootA] += size[rootB];
        groups--;
        return true;
    }

    /**
     * Checks whether two elements are in the same group.
     *
     * @param a first element
     * @param b second element
     * @return <code>true</code> if they are together
     */
    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    /**
     * Returns the number of groups.
     *
     * @return number of groups
     */
    public int groups() {
        return groups;
    }
}
