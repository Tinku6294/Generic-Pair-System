import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main Class - Entry Point for Generic Pair Management System
 * 
 * This program demonstrates:
 * - Single type parameter generics (GenericPair<T>)
 * - Dual type parameter generics (DualGenericPair<T, U>)
 * - Type safety
 * - Object comparison
 * - Pair management operations
 */
public class Main {
    /**
     * Main method to launch the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set look and feel to system default
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            // Create and display the GUI
            PairGUI gui = new PairGUI();
            gui.setVisible(true);
        });
        
        // Demonstrate type safety with console examples
        demonstrateTypeSafety();
    }
    
    /**
     * Demonstrate type safety features of the generic pair system
     */
    private static void demonstrateTypeSafety() {
        System.out.println("=== Generic Pair System - Type Safety Demonstration ===\n");
        
        // Demonstrate Single Type Parameter Generic
        System.out.println("1. Single Type Parameter Generic (GenericPair<T>):");
        GenericPair<String> stringPair = new GenericPair<>("Hello", "World");
        System.out.println("   String Pair: " + stringPair);
        
        GenericPair<Integer> intPair = new GenericPair<>(10, 20);
        System.out.println("   Integer Pair: " + intPair);
        
        // Demonstrate Dual Type Parameter Generic
        System.out.println("\n2. Dual Type Parameter Generic (DualGenericPair<T, U>):");
        DualGenericPair<String, Integer> mixedPair1 = new DualGenericPair<>("Age", 25);
        System.out.println("   Mixed Pair (String, Integer): " + mixedPair1);
        
        DualGenericPair<Integer, String> mixedPair2 = new DualGenericPair<>(100, "Score");
        System.out.println("   Mixed Pair (Integer, String): " + mixedPair2);
        
        // Demonstrate Type Safety
        System.out.println("\n3. Type Safety Demonstration:");
        System.out.println("   - Compile-time type checking ensures type safety");
        System.out.println("   - Cannot mix incompatible types without explicit casting");
        System.out.println("   - Generic types are preserved at compile time");
        
        // Demonstrate Object Comparison
        System.out.println("\n4. Object Comparison:");
        GenericPair<String> pair1 = new GenericPair<>("A", "B");
        GenericPair<String> pair2 = new GenericPair<>("A", "B");
        GenericPair<String> pair3 = new GenericPair<>("A", "C");
        
        System.out.println("   Pair1: " + pair1);
        System.out.println("   Pair2: " + pair2);
        System.out.println("   Pair3: " + pair3);
        System.out.println("   Pair1.equals(Pair2): " + pair1.equals(pair2));
        System.out.println("   Pair1.equals(Pair3): " + pair1.equals(pair3));
        
        System.out.println("\n=== GUI Application Launched ===");
        System.out.println("Use the GUI to interact with the pair management system.");
    }
}

