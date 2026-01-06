/**
 * Generic Pair Class with Single Type Parameter
 * This class demonstrates single type parameter generics
 * Both elements must be of the same type
 * 
 * @param <T> The type of both elements in the pair
 */
public class GenericPair<T> {
    private T first;
    private T second;
    
    /**
     * Constructor to initialize a pair with two elements of the same type
     * @param first The first element
     * @param second The second element
     */
    public GenericPair(T first, T second) {
        this.first = first;
        this.second = second;
    }
    
    /**
     * Get the first element
     * @return The first element
     */
    public T getFirst() {
        return first;
    }
    
    /**
     * Get the second element
     * @return The second element
     */
    public T getSecond() {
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
    public void setSecond(T second) {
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
        
        GenericPair<?> pair = (GenericPair<?>) obj;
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

