package topics.branchandbound.utils;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * <h2>State Space Tree Node</h2>
 * <p>
 * An abstract representation of a state within the execution 
 * tree of a <strong>Branch and Bound</strong> algorithmic process. 
 * </p>
 * <p>
 * This class establishes the common contract of any state node, 
 * providing built-in mechanisms for unique identification, lineage tracking (parenting), 
 * depth monitoring, and heuristic cost evaluation. It implements the <code>Comparable</code> 
 * interface to allow automatic prioritization within the execution engine's exploration queue.
 * </p>
 *
 * @author vicegd
 */
public abstract class Node implements Comparable<Node> {
    
    /**
     * The immutable unique identifier for this specific state configuration.
     */
    protected final UUID id;
    
    /**
     * The unique identifier of the preceding node from which this state was derived, 
     * allowing the extraction of the final path lineage.
     */
    protected UUID parentId;
    
    /**
     * The depth of this state within the execution tree. Represents the 
     * number of discrete moves or transitions applied since the root node.
     */
    protected int depth;
    
    /**
     * The calculated lower-bound metric evaluating the optimistic cost of this state.
     */
    protected int heuristicValue;

    /**
     * Initializes the foundational properties of a new state node, generating 
     * its unique identity and establishing it as a root with no parent by default.
     */
    protected Node() {
        this.id = UUID.randomUUID();
        this.parentId = null;
        this.depth = 0;
    }
    
    /**
     * Retrieves the unique identifier of this node.
     *
     * @return The UUID assigned to this state.
     */
    public UUID getId() {
        return id;
    }
    
    /**
     * Retrieves the unique identifier of the parent node.
     *
     * @return The UUID of the parent state, or <code>null</code> if this is the root.
     */
    public UUID getParentId() {
        return parentId;
    }
    
    /**
     * Retrieves the execution depth of this state.
     *
     * @return The integer depth level within the execution tree.
     */
    public int getDepth() {
        return depth;
    }
    
    /**
     * Retrieves the optimistic heuristic evaluation cost of this state.
     *
     * @return The calculated integer bounding value.
     */
    public int getHeuristicValue() { 
        return heuristicValue; 
    }

    /**
     * Checks equivalence between this state and another object.
     * <p>
     * By default, it determines equivalence by comparing the serialized string 
     * representation of the states. Subclasses may override this behavior if a 
     * more efficient comparison (e.g., matrix hashing) is required.
     * </p>
     *
     * @param obj The target object to compare against.
     * @return <code>true</code> if the states are structurally equivalent; <code>false</code> otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Node other)) {
            return false;
        }
        return Objects.equals(this.toString(), other.toString());
    }

    /**
     * Consistent with {@link #equals(Object)}: two nodes that represent the same state have the same hash.
     * The heap keeps the explored states in a {@code HashSet}; without this method, repeated states are
     * never recognised, the search explores them again and again, and it runs out of memory.
     */
    @Override
    public int hashCode() {
        return Objects.hash(toString());
    }

    /**
     * Establishes the preliminary upper-bound limit to trigger the initial pruning phase.
     * <p>
     * By default, this assumes no prior domain knowledge, returning the maximum 
     * theoretical integer value. Subclasses should override this method to provide 
     * a tighter bound (e.g., a greedy heuristic estimate) if available.
     * </p>
     *
     * @return The initial upper bound estimate.
     */
    public int initialValuePruneLimit() {
        return Integer.MAX_VALUE; 
    }
    
    /**
     * Defines the prioritization logic for the execution engine's priority queue.
     * States with a lower heuristic value are granted higher priority, enforcing 
     * the Best-First Search exploration pattern.
     *
     * @param other The competing state node to compare against.
     * @return A negative integer, zero, or a positive integer as this node is prioritized 
     * higher, equal to, or lower than the specified node.
     */
    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.heuristicValue, other.heuristicValue);
    }
    
    /**
     * Computes the specific lower-bound 
     * heuristic estimate for this state configuration.
     */
    public abstract void calculateHeuristicValue();
    
    /**
     * Generates all valid state configurations extending from 
     * this node.
     *
     * @return A list containing the resulting child nodes.
     */
    public abstract List<Node> expand();
    
    /**
     * Determines whether the current node represents a fully resolved configuration 
     * satisfying all problem constraints.
     *
     * @return <code>true</code> if the state is a complete solution; <code>false</code> otherwise.
     */
    public abstract boolean isSolution();
}