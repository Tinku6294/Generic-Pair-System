/**
 * Generic Pair Class with Dual Type Parameters
 * This class demonstrates dual type parameter generics
 * The two elements can be of different types
 * 
 * @param <T> The type of the first element
 * @param <U> The type of the second element
 */
public class DualGenericPair<T, U> {
    private T first;
    private U second;
    
    /**
     * Constructor to initialize a pair with two elements of different types
     * @param first The first element of type T
     * @param second The second element of type U
     */
    public DualGenericPair(T first, U second) {
        this.first = first;
        this.second = second;
    }
    
    /**
     * Get the first element
     * @return The first element of type T
     */
    public T getFirst() {
        return first;
    }
    
    /**
     * Get the second element
     * @return The second element of type U
     */
    public U getSecond() {
        return second;
    }
    
    /**
     * Set the first element
     * @param first The new first element
     */
    public void setFirst(T first) {
        this.first = first;
    }
    
    /**
     * Set the second element
     * @param second The new second element
     */
    public void setSecond(U second) {
        this.second = second;
    }
    
    /**
     * Check if the pair is empty (both elements are null)
     * @return true if both elements are null
     */
    public boolean isEmpty() {
        return first == null && second == null;
    }
    
    /**
     * Clear both elements of the pair
     */
    public void clear() {
        this.first = null;
        this.second = null;
    }
    
    /**
     * Clear only the first element
     */
    public void clearFirst() {
        this.first = null;
    }
    
    /**
     * Clear only the second element
     */
    public void clearSecond() {
        this.second = null;
    }
    
    /**
     * String representation of the pair
     * @return String representation
     */
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
    
    /**
     * Compare this pair with an Object class instance
     * Demonstrates type safety comparison
     * @param obj The object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        DualGenericPair<?, ?> pair = (DualGenericPair<?, ?>) obj;
        if (first != null ? !first.equals(pair.first) : pair.first != null) return false;
        return second != null ? second.equals(pair.second) : pair.second == null;
    }
    
    @Override
    public int hashCode() {
        int result = first != null ? first.hashCode() : 0;
        result = 31 * result + (second != null ? second.hashCode() : 0);
        return result;
    }
}

