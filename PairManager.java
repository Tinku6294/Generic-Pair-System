import java.util.ArrayList;
import java.util.List;

/**
 * Pair Manager Class
 * Manages a collection of dual generic pairs
 * Provides functionality to add, remove, display, and search pairs
 */
public class PairManager {
    private List<DualGenericPair<Object, Object>> pairs;
    
    /**
     * Constructor to initialize the pair manager
     */
    public PairManager() {
        this.pairs = new ArrayList<>();
    }
    
    /**
     * Add a new pair to the collection
     * @param first The first element (can be any type)
     * @param second The second element (can be any type)
     * @return true if pair was added successfully
     */
    public boolean addPair(Object first, Object second) {
        if (first == null && second == null) {
            return false; // Don't add empty pairs
        }
        DualGenericPair<Object, Object> pair = new DualGenericPair<>(first, second);
        pairs.add(pair);
        return true;
    }
    
    /**
     * Remove a pair by index
     * @param index The index of the pair to remove (1-based)
     * @return true if pair was removed successfully
     */
    public boolean removePair(int index) {
        if (isValidIndex(index)) {
            pairs.remove(index - 1);
            return true;
        }
        return false;
    }
    
    /**
     * Remove only the first element of a pair at given index
     * @param index The index of the pair (1-based)
     * @return true if first element was cleared successfully
     */
    public boolean removeFirstElement(int index) {
        if (isValidIndex(index)) {
            pairs.get(index - 1).clearFirst();
            return true;
        }
        return false;
    }

    /**
     * Update only the first element of a pair at given index
     * @param index The index of the pair (1-based)
     * @param newValue The new first element value
     * @return true if update succeeded
     */
    public boolean updateFirstElement(int index, Object newValue) {
        if (isValidIndex(index)) {
            pairs.get(index - 1).setFirst(newValue);
            return true;
        }
        return false;
    }
    
    /**
     * Remove only the second element of a pair at given index
     * @param index The index of the pair (1-based)
     * @return true if second element was cleared successfully
     */
    public boolean removeSecondElement(int index) {
        if (isValidIndex(index)) {
            pairs.get(index - 1).clearSecond();
            return true;
        }
        return false;
    }

    /**
     * Update only the second element of a pair at given index
     * @param index The index of the pair (1-based)
     * @param newValue The new second element value
     * @return true if update succeeded
     */
    public boolean updateSecondElement(int index, Object newValue) {
        if (isValidIndex(index)) {
            pairs.get(index - 1).setSecond(newValue);
            return true;
        }
        return false;
    }

    /**
     * Update both elements of a pair at given index
     * @param index The index of the pair (1-based)
     * @param first The new first element
     * @param second The new second element
     * @return true if update succeeded and at least one value is non-null
     */
    public boolean updatePair(int index, Object first, Object second) {
        if (!isValidIndex(index)) {
            return false;
        }
        if (first == null && second == null) {
            return false; // avoid setting both to null; use delete for clearing
        }
        DualGenericPair<Object, Object> pair = pairs.get(index - 1);
        if (first != null) {
            pair.setFirst(first);
        }
        if (second != null) {
            pair.setSecond(second);
        }
        return true;
    }
    
    /**
     * Get a pair by index (1-based)
     * @param index The index of the pair
     * @return The pair at the given index, or null if invalid index
     */
    public DualGenericPair<Object, Object> getPair(int index) {
        if (isValidIndex(index)) {
            return pairs.get(index - 1);
        }
        return null;
    }
    
    /**
     * Get all pairs as a list
     * @return List of all pairs
     */
    public List<DualGenericPair<Object, Object>> getAllPairs() {
        return new ArrayList<>(pairs);
    }
    
    /**
     * Display all pairs
     * @return String representation of all pairs
     */
    public String displayAllPairs() {
        if (pairs.isEmpty()) {
            return "No pairs available.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Total Pairs: ").append(pairs.size()).append("\n\n");
        
        for (int i = 0; i < pairs.size(); i++) {
            DualGenericPair<Object, Object> pair = pairs.get(i);
            sb.append("Pair ").append(i + 1).append(": ");
            sb.append(pair.toString());
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * Search for a specific pair by both elements
     * @param first The first element to search for
     * @param second The second element to search for
     * @return List of indices (1-based) where the pair was found
     */
    public List<Integer> searchPair(Object first, Object second) {
        List<Integer> indices = new ArrayList<>();
        
        for (int i = 0; i < pairs.size(); i++) {
            DualGenericPair<Object, Object> pair = pairs.get(i);
            if (pair.getFirst() != null && pair.getFirst().equals(first) &&
                pair.getSecond() != null && pair.getSecond().equals(second)) {
                indices.add(i + 1);
            }
        }
        
        return indices;
    }
    
    /**
     * Search for pairs containing a specific first element
     * @param first The first element to search for
     * @return List of indices (1-based) where the first element was found
     */
    public List<Integer> searchByFirst(Object first) {
        List<Integer> indices = new ArrayList<>();
        
        for (int i = 0; i < pairs.size(); i++) {
            DualGenericPair<Object, Object> pair = pairs.get(i);
            if (pair.getFirst() != null && pair.getFirst().equals(first)) {
                indices.add(i + 1);
            }
        }
        
        return indices;
    }
    
    /**
     * Search for pairs containing a specific second element
     * @param second The second element to search for
     * @return List of indices (1-based) where the second element was found
     */
    public List<Integer> searchBySecond(Object second) {
        List<Integer> indices = new ArrayList<>();
        
        for (int i = 0; i < pairs.size(); i++) {
            DualGenericPair<Object, Object> pair = pairs.get(i);
            if (pair.getSecond() != null && pair.getSecond().equals(second)) {
                indices.add(i + 1);
            }
        }
        
        return indices;
    }
    
    /**
     * Get the total number of pairs
     * @return The number of pairs
     */
    public int getPairCount() {
        return pairs.size();
    }
    
    /**
     * Check if an index is valid (1-based)
     * @param index The index to validate
     * @return true if index is valid
     */
    private boolean isValidIndex(int index) {
        return index >= 1 && index <= pairs.size();
    }
    
    /**
     * Clear all pairs
     */
    public void clearAll() {
        pairs.clear();
    }
    
    /**
     * Check if the manager is empty
     * @return true if no pairs exist
     */
    public boolean isEmpty() {
        return pairs.isEmpty();
    }
}

