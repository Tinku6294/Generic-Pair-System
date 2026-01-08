import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * GUI Frontend for Generic Pair System
 * Provides interactive interface for managing pairs
 */
public class PairGUI extends JFrame {
    private PairManager pairManager;

    // Components
    private JTextField firstInput;
    private JTextField secondInput;
    private JTextArea displayArea;
    private JTextField indexInput;
    private JTextField searchFirstInput;
    private JTextField searchSecondInput;
    private JTextArea searchResultArea;
    private JTextField updateFirstInput;
    private JTextField updateSecondInput;

    /**
     * Constructor to initialize the GUI
     */
    public PairGUI() {
        pairManager = new PairManager();
        initializeGUI();
    }

    /**
     * Utility method to create styled buttons with consistent formatting
     * @param text Button text
     * @param bgColor Background color
     * @param width Button width
     * @param height Button height
     * @return Styled JButton
     */
    private JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);  // Text color set to BLACK
        button.setPreferredSize(new Dimension(width, height));
        button.setMinimumSize(new Dimension(width, height));
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);  // Remove focus border
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));  // Hand cursor on hover
        return button;
    }

    /**
     * Initialize all GUI components
     */
    private void initializeGUI() {
        setTitle("Generic Pair Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setSize(1000, 750);
        setLocationRelativeTo(null);

        // Create main panels
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Left Panel - Input Operations
        JPanel leftPanel = createInputPanel();

        // Center Panel - Display Area
        JPanel centerPanel = createDisplayPanel();

        // Right Panel - Search and Delete Operations
        JPanel rightPanel = createOperationsPanel();

        // Add panels to main panel
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        add(mainPanel, BorderLayout.CENTER);

        // Add status bar
        JLabel statusBar = new JLabel("Ready | Total Pairs: 0");
        statusBar.setBorder(BorderFactory.createLoweredBevelBorder());
        add(statusBar, BorderLayout.SOUTH);

        // Update display initially
        updateDisplay();
    }

    /**
     * Create the input panel for adding pairs and search
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Add New Pair & Search",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14)
        ));
        panel.setPreferredSize(new Dimension(280, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Add New Pair Section
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel addLabel = new JLabel("Add New Pair:");
        addLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(addLabel, gbc);

        // First Element Input
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("First Element:"), gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        firstInput = new JTextField(15);
        panel.add(firstInput, gbc);

        // Second Element Input
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Second Element:"), gbc);
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        secondInput = new JTextField(15);
        panel.add(secondInput, gbc);

        // Add Button - Using styled button utility
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 5, 5);
        JButton addButton = createStyledButton("Add Pair", new Color(76, 175, 80), 200, 40);
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.addActionListener(e -> addPair());
        panel.add(addButton, gbc);

        // Clear All Button
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.insets = new Insets(5, 5, 15, 5);
        JButton clearAllButton = createStyledButton("Clear All Pairs", new Color(244, 67, 54), 200, 40);
        clearAllButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearAllButton.addActionListener(e -> clearAllPairs());
        panel.add(clearAllButton, gbc);

        // Search Section
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.insets = new Insets(15, 5, 5, 5);
        JLabel searchLabel = new JLabel("Search Pairs:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(searchLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 8;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(new JLabel("First:"), gbc);
        gbc.gridx = 0; gbc.gridy = 9;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        searchFirstInput = new JTextField(15);
        panel.add(searchFirstInput, gbc);

        gbc.gridx = 0; gbc.gridy = 10;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Second:"), gbc);
        gbc.gridx = 0; gbc.gridy = 11;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        searchSecondInput = new JTextField(15);
        panel.add(searchSecondInput, gbc);

        // Search Button
        gbc.gridx = 0; gbc.gridy = 12;
        gbc.insets = new Insets(8, 5, 5, 5);
        JButton searchButton = createStyledButton("Search", new Color(66, 165, 245), 200, 35);
        searchButton.addActionListener(e -> searchPairs());
        panel.add(searchButton, gbc);

        // Search All Pair Button - NEW
        gbc.gridx = 0; gbc.gridy = 13;
        gbc.insets = new Insets(5, 5, 5, 5);
        JButton searchAllPairButton = createStyledButton("Search All Pair", new Color(156, 39, 176), 200, 35);
        searchAllPairButton.addActionListener(e -> searchAllPair());
        panel.add(searchAllPairButton, gbc);

        // Search Result Area
        gbc.gridx = 0; gbc.gridy = 14;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 0.3;
        gbc.insets = new Insets(5, 5, 5, 5);
        searchResultArea = new JTextArea(4, 15);
        searchResultArea.setEditable(false);
        searchResultArea.setFont(new Font("Courier New", Font.PLAIN, 10));
        searchResultArea.setBackground(new Color(255, 255, 224));
        JScrollPane searchScroll = new JScrollPane(searchResultArea);
        panel.add(searchScroll, gbc);

        // Type Info
        gbc.gridx = 0; gbc.gridy = 15;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;
        gbc.insets = new Insets(10, 5, 5, 5);
        JLabel typeInfo = new JLabel("<html><center>Note: Enter integers<br>or strings</center></html>");
        typeInfo.setFont(new Font("Arial", Font.ITALIC, 10));
        typeInfo.setForeground(Color.GRAY);
        panel.add(typeInfo, gbc);

        return panel;
    }

    /**
     * Create the display panel
     */
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "All Pairs Display",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14)
        ));

        displayArea = new JTextArea(20, 30);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        displayArea.setBackground(new Color(245, 245, 245));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        panel.add(scrollPane, BorderLayout.CENTER);

        // Refresh Button - Using styled button utility
        JButton refreshButton = createStyledButton("Refresh Display", new Color(100, 181, 246), 200, 40);
        refreshButton.addActionListener(e -> updateDisplay());
        panel.add(refreshButton, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Create the operations panel for delete and update
     */
    private JPanel createOperationsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Operations",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14)
        ));
        panel.setPreferredSize(new Dimension(280, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Index Input Section - NEW at top
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel indexLabel = new JLabel("Index Input:");
        indexLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(indexLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.insets = new Insets(5, 8, 5, 8);
        panel.add(new JLabel("Index (1-based):"), gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        indexInput = new JTextField(15);
        panel.add(indexInput, gbc);

        // Delete Section
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        gbc.insets = new Insets(15, 8, 5, 8);
        JLabel deleteLabel = new JLabel("Delete by Index:");
        deleteLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(deleteLabel, gbc);

        // Delete Buttons - Using styled button utility
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.insets = new Insets(5, 8, 4, 8);
        JButton deleteFirstButton = createStyledButton("Delete First", new Color(255, 183, 77), 200, 35);
        deleteFirstButton.addActionListener(e -> deleteFirstElement());
        panel.add(deleteFirstButton, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.insets = new Insets(4, 8, 4, 8);
        JButton deleteSecondButton = createStyledButton("Delete Second", new Color(255, 183, 77), 200, 35);
        deleteSecondButton.addActionListener(e -> deleteSecondElement());
        panel.add(deleteSecondButton, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.insets = new Insets(4, 8, 10, 8);
        JButton deleteBothButton = createStyledButton("Delete Both", new Color(239, 154, 154), 200, 35);
        deleteBothButton.addActionListener(e -> deleteBothElements());
        panel.add(deleteBothButton, gbc);

        // View by Index Button - Using styled button utility
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.insets = new Insets(10, 8, 5, 8);
        JButton viewButton = createStyledButton("View Pair by Index", new Color(186, 104, 200), 200, 35);
        viewButton.addActionListener(e -> viewPairByIndex());
        panel.add(viewButton, gbc);

        // Update Section
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.insets = new Insets(12, 8, 5, 8);
        JLabel updateLabel = new JLabel("Update by Index:");
        updateLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(updateLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 9;
        gbc.insets = new Insets(5, 8, 0, 8);
        panel.add(new JLabel("New First Value:"), gbc);
        gbc.gridx = 0; gbc.gridy = 10;
        updateFirstInput = new JTextField(15);
        panel.add(updateFirstInput, gbc);

        gbc.gridx = 0; gbc.gridy = 11;
        gbc.insets = new Insets(5, 8, 0, 8);
        panel.add(new JLabel("New Second Value:"), gbc);
        gbc.gridx = 0; gbc.gridy = 12;
        updateSecondInput = new JTextField(15);
        panel.add(updateSecondInput, gbc);

        // Update Buttons
        gbc.gridx = 0; gbc.gridy = 13;
        gbc.insets = new Insets(8, 8, 4, 8);
        JButton updateFirstButton = createStyledButton("Update First", new Color(129, 199, 132), 200, 35);
        updateFirstButton.addActionListener(e -> updateFirstValue());
        panel.add(updateFirstButton, gbc);

        gbc.gridx = 0; gbc.gridy = 14;
        gbc.insets = new Insets(4, 8, 4, 8);
        JButton updateSecondButton = createStyledButton("Update Second", new Color(129, 199, 132), 200, 35);
        updateSecondButton.addActionListener(e -> updateSecondValue());
        panel.add(updateSecondButton, gbc);

        gbc.gridx = 0; gbc.gridy = 15;
        gbc.insets = new Insets(4, 8, 5, 8);
        JButton updateBothButton = createStyledButton("Update Both", new Color(102, 187, 106), 200, 35);
        updateBothButton.addActionListener(e -> updateBothValues());
        panel.add(updateBothButton, gbc);

        return panel;
    }

    /**
     * Add a new pair
     */
    private void addPair() {
        String firstStr = firstInput.getText().trim();
        String secondStr = secondInput.getText().trim();

        if (firstStr.isEmpty() && secondStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter at least one element!",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Try to parse as integer, otherwise keep as string
        Object first = parseValue(firstStr);
        Object second = parseValue(secondStr);

        if (pairManager.addPair(first, second)) {
            firstInput.setText("");
            secondInput.setText("");
            updateDisplay();
            showMessage("Pair added successfully!", "Success");
        } else {
            showMessage("Failed to add pair!", "Error");
        }
    }

    /**
     * Clear all pairs with confirmation - NEW METHOD
     */
    private void clearAllPairs() {
        int pairCount = pairManager.getPairCount();

        if (pairCount == 0) {
            showMessage("No pairs to clear!", "Information");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete all " + pairCount + " pair(s)?",
                "Confirm Clear All",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            pairManager.clearAll();
            updateDisplay();
            showMessage("All pairs have been cleared!", "Success");
        }
    }

    /**
     * Parse a string value to Integer if possible, otherwise return as String
     */
    private Object parseValue(String value) {
        if (value.isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return value; // Return as string
        }
    }

    /**
     * Update the display area with all pairs
     */
    private void updateDisplay() {
        displayArea.setText(pairManager.displayAllPairs());
        updateStatusBar();
    }

    /**
     * Update the status bar
     */
    private void updateStatusBar() {
        JLabel statusBar = (JLabel) ((BorderLayout) getContentPane().getLayout()).getLayoutComponent(BorderLayout.SOUTH);
        if (statusBar != null) {
            statusBar.setText("Ready | Total Pairs: " + pairManager.getPairCount());
        }
    }

    /**
     * Search for pairs
     */
    private void searchPairs() {
        String firstStr = searchFirstInput.getText().trim();
        String secondStr = searchSecondInput.getText().trim();

        if (firstStr.isEmpty() && secondStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter at least one search value!",
                    "Search Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Integer> results;

        if (!firstStr.isEmpty() && !secondStr.isEmpty()) {
            // Search for exact pair match
            Object first = parseValue(firstStr);
            Object second = parseValue(secondStr);
            results = pairManager.searchPair(first, second);
            searchResultArea.setText("Searching for pair: (" + first + ", " + second + ")\n\n");
        } else if (!firstStr.isEmpty()) {
            // Search by first element
            Object first = parseValue(firstStr);
            results = pairManager.searchByFirst(first);
            searchResultArea.setText("Searching for first element: " + first + "\n\n");
        } else {
            // Search by second element
            Object second = parseValue(secondStr);
            results = pairManager.searchBySecond(second);
            searchResultArea.setText("Searching for second element: " + second + "\n\n");
        }

        if (results.isEmpty()) {
            searchResultArea.append("No pairs found.");
        } else {
            searchResultArea.append("Found at index(es): " + results.toString());
        }
    }

    /**
     * Search for all pairs matching both first and second elements exactly
     */
    private void searchAllPair() {
        String firstStr = searchFirstInput.getText().trim();
        String secondStr = searchSecondInput.getText().trim();

        if (firstStr.isEmpty() || secondStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both first and second values to search for exact pair matches!",
                    "Search All Pair Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object first = parseValue(firstStr);
        Object second = parseValue(secondStr);
        List<Integer> results = pairManager.searchPair(first, second);

        searchResultArea.setText("Searching for ALL pairs matching:\n");
        searchResultArea.append("First: " + first + "\n");
        searchResultArea.append("Second: " + second + "\n\n");

        if (results.isEmpty()) {
            searchResultArea.append("No matching pairs found.");
        } else {
            searchResultArea.append("Found " + results.size() + " matching pair(s) at index(es):\n");
            for (Integer index : results) {
                DualGenericPair<Object, Object> pair = pairManager.getPair(index);
                if (pair != null) {
                    searchResultArea.append("  Index " + index + ": " + pair.toString() + "\n");
                }
            }
        }
    }

    /**
     * Delete the first element of a pair
     */
    private void deleteFirstElement() {
        String indexStr = indexInput.getText().trim();
        if (indexStr.isEmpty()) {
            showMessage("Please enter an index!", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            if (pairManager.removeFirstElement(index)) {
                updateDisplay();
                showMessage("First element deleted successfully!", "Success");
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Delete the second element of a pair
     */
    private void deleteSecondElement() {
        String indexStr = indexInput.getText().trim();
        if (indexStr.isEmpty()) {
            showMessage("Please enter an index!", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            if (pairManager.removeSecondElement(index)) {
                updateDisplay();
                showMessage("Second element deleted successfully!", "Success");
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Delete both elements (remove entire pair)
     */
    private void deleteBothElements() {
        String indexStr = indexInput.getText().trim();
        if (indexStr.isEmpty()) {
            showMessage("Please enter an index!", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            if (pairManager.removePair(index)) {
                updateDisplay();
                showMessage("Pair deleted successfully!", "Success");
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Update only the first element of a pair
     */
    private void updateFirstValue() {
        String indexStr = indexInput.getText().trim();
        String newValueStr = updateFirstInput.getText().trim();

        if (indexStr.isEmpty() || newValueStr.isEmpty()) {
            showMessage("Enter index and new first value.", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            Object newValue = parseValue(newValueStr);
            if (pairManager.updateFirstElement(index, newValue)) {
                updateDisplay();
                showMessage("First element updated.", "Success");
                updateFirstInput.setText("");
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Update only the second element of a pair
     */
    private void updateSecondValue() {
        String indexStr = indexInput.getText().trim();
        String newValueStr = updateSecondInput.getText().trim();

        if (indexStr.isEmpty() || newValueStr.isEmpty()) {
            showMessage("Enter index and new second value.", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            Object newValue = parseValue(newValueStr);
            if (pairManager.updateSecondElement(index, newValue)) {
                updateDisplay();
                showMessage("Second element updated.", "Success");
                updateSecondInput.setText("");
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Update both elements of a pair (only fields provided will update)
     */
    private void updateBothValues() {
        String indexStr = indexInput.getText().trim();
        String firstStr = updateFirstInput.getText().trim();
        String secondStr = updateSecondInput.getText().trim();

        if (indexStr.isEmpty()) {
            showMessage("Enter index to update.", "Input Error");
            return;
        }
        if (firstStr.isEmpty() && secondStr.isEmpty()) {
            showMessage("Enter a new first and/or second value.", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            Object firstVal = firstStr.isEmpty() ? null : parseValue(firstStr);
            Object secondVal = secondStr.isEmpty() ? null : parseValue(secondStr);

            if (pairManager.updatePair(index, firstVal, secondVal)) {
                updateDisplay();
                showMessage("Pair updated successfully.", "Success");
                updateFirstInput.setText("");
                updateSecondInput.setText("");
            } else {
                showMessage("Invalid index or empty update. Please try again.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * View a specific pair by index
     */
    private void viewPairByIndex() {
        String indexStr = indexInput.getText().trim();
        if (indexStr.isEmpty()) {
            showMessage("Please enter an index!", "Input Error");
            return;
        }

        try {
            int index = Integer.parseInt(indexStr);
            DualGenericPair<Object, Object> pair = pairManager.getPair(index);

            if (pair != null) {
                String message = "Pair at index " + index + ":\n\n";
                message += "First Element: " + (pair.getFirst() != null ? pair.getFirst() : "null") + "\n";
                message += "Second Element: " + (pair.getSecond() != null ? pair.getSecond() : "null") + "\n";
                message += "\nFull Pair: " + pair.toString();

                JOptionPane.showMessageDialog(this, message, "Pair Details", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("Invalid index! Please enter a valid index.", "Error");
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number for index!", "Error");
        }
    }

    /**
     * Show a message dialog
     */
    private void showMessage(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PairGUI gui = new PairGUI();
            gui.setVisible(true);
        });
    }
}