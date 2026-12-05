package topics.branchandbound.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.UUID;

/**
 * <h2>Priority Queue of Nodes (Heap)</h2>
 * <p>
 * Stores the live nodes of a <strong>Branch and Bound</strong> search, ordered by
 * their heuristic value, so that the most promising node is always expanded first.
 * </p>
 * <p>
 * It also keeps the nodes that have already been expanded, for two reasons: to
 * rebuild the path from the solution back to the root, and to avoid inserting a
 * state that has already been explored (which would cause infinite loops in
 * problems such as the 8-puzzle).
 * </p>
 *
 * @author vicegd
 * @see topics.branchandbound.utils.threads.HeapThreads
 */
public class Heap {

    /**
     * Live nodes, waiting to be expanded.
     */
    protected PriorityQueue<Node> nodes;

    /**
     * Expanded nodes, by ID, used to rebuild the path to the solution.
     */
    private final Map<UUID, Node> usedNodes;

    /**
     * Expanded states, used to detect repeated states in <code>O(1)</code>.
     */
    private final Set<Node> exploredStates;

    /**
     * Creates an empty heap.
     */
    public Heap() {
        nodes = new PriorityQueue<>();
        usedNodes = new HashMap<>();
        exploredStates = new HashSet<>();
    }

    /**
     * Removes all the live nodes.
     */
    public void createEmpty() {
        nodes.clear();
    }

    /**
     * Inserts a node, unless an equivalent state has already been expanded.
     *
     * @param node The node to insert.
     */
    public void insert(Node node) {
        if (!exploredStates.contains(node)) {
            nodes.add(node);
        }
    }

    /**
     * Checks whether there are no live nodes.
     *
     * @return <code>true</code> if the heap is empty, <code>false</code> otherwise.
     */
    public boolean empty() {
        return nodes.isEmpty();
    }

    /**
     * Returns the heuristic value of the best live node, without removing it.
     *
     * @return The heuristic value of the best node.
     */
    public int estimateBest() {
        return nodes.peek().getHeuristicValue();
    }

    /**
     * Removes and returns the best live node, and records it as expanded.
     *
     * @return The best node.
     */
    public Node extractBestNode() {
        Node node = nodes.poll();
        usedNodes.put(node.getId(), node); // It may be part of the solution path
        exploredStates.add(node);          // Do not insert this state again
        return node;
    }

    /**
     * Rebuilds the path from a node (usually the solution) back to the root.
     *
     * @param node The last node of the path.
     * @return The nodes from {@code node} up to the root, in that order.
     */
    public ArrayList<Node> extractUsedNodesFrom(Node node) {
        ArrayList<Node> result = new ArrayList<>();
        result.add(node);
        UUID parentId = node.getParentId();
        while (parentId != null) {
            node = usedNodes.get(parentId);
            result.add(node);
            parentId = node.getParentId();
        }
        return result;
    }
}
