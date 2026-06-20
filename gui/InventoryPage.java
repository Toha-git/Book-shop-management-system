package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import entity.*;
import files.*;
import manager.*;

public class InventoryPage implements ActionListener {

    JFrame frame = new JFrame("Inventory Page");
    Font font14 = new Font("Cambria", Font.BOLD, 14);
    Font font18 = new Font("Cambria", Font.BOLD, 18);

    // Labels
    JLabel idLabel, nameLabel, authorLabel, editionLabel, pagesLabel,
           languageLabel, priceLabel, quantityLabel, bookTypeLabel,
           durationLabel, audioTypeLabel;

    // Text fields
    JTextField idField, nameField, authorField, editionField, pagesField,
               languageField, priceField, quantityField, durationField, audioTypeField;

    // Book type selector
    JComboBox<String> bookTypeCombo;

    // Buttons
    JButton addBtn, updateBtn, saveBtn;

    // Display
    JTextArea screen;

    Inventory inventory = new Inventory();

    public InventoryPage() {
        frame.setSize(730, 720);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(245, 245, 250));

        FileIO.loadFromFile(inventory);

        // --- Title ---
        JLabel welcomeLabel = new JLabel("  Book Shop Management");
        welcomeLabel.setBounds(10, 10, 300, 35);
        welcomeLabel.setFont(font18);
        welcomeLabel.setOpaque(true);
        welcomeLabel.setBackground(new Color(255, 204, 0));
        welcomeLabel.setForeground(Color.BLACK);
        frame.add(welcomeLabel);

        // --- Form layout ---
        int x = 10, y = 58, w = 110, h = 30, xGap = 8, yGap = 8;

        idLabel    = createLabel(x, y, w, h, "Product ID");
        idField    = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        nameLabel  = createLabel(x, y, w, h, "Name");
        nameField  = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        authorLabel = createLabel(x, y, w, h, "Author");
        authorField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        editionLabel = createLabel(x, y, w, h, "Edition");
        editionField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        pagesLabel = createLabel(x, y, w, h, "Pages");
        pagesField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        languageLabel = createLabel(x, y, w, h, "Language");
        languageField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        priceLabel = createLabel(x, y, w, h, "Price");
        priceField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        quantityLabel = createLabel(x, y, w, h, "Quantity");
        quantityField = createTextField(x + w + xGap, y, 110, h, "");
        y += h + yGap;

        // --- Book type selector ---
        bookTypeLabel = createLabel(x, y, w, h, "Book Type");
        bookTypeCombo = new JComboBox<>(new String[]{"Physical Book", "Audio Book"});
        bookTypeCombo.setBounds(x + w + xGap, y, 110, h);
        bookTypeCombo.setFont(font14);
        bookTypeCombo.addItemListener(e -> {
            boolean isAudio = "Audio Book".equals(bookTypeCombo.getSelectedItem());
            durationField.setEnabled(isAudio);
            audioTypeField.setEnabled(isAudio);
            durationLabel.setForeground(isAudio ? Color.BLACK : Color.GRAY);
            audioTypeLabel.setForeground(isAudio ? Color.BLACK : Color.GRAY);
        });
        frame.add(bookTypeCombo);
        y += h + yGap;

        // --- AudioBook-specific fields (disabled by default) ---
        durationLabel = createLabel(x, y, w, h, "Duration (h)");
        durationField = createTextField(x + w + xGap, y, 110, h, "");
        durationField.setEnabled(false);
        durationLabel.setForeground(Color.GRAY);
        y += h + yGap;

        audioTypeLabel = createLabel(x, y, w, h, "Audio Format");
        audioTypeField = createTextField(x + w + xGap, y, 110, h, "");
        audioTypeField.setEnabled(false);
        audioTypeLabel.setForeground(Color.GRAY);
        y += h + yGap + 4;

        // --- Buttons (fixed: foreground colours now contrast with background) ---
        addBtn = createButton(x, y, 228, h, "Add Book");
        addBtn.setBackground(new Color(34, 139, 34));   // forest green
        addBtn.setForeground(Color.WHITE);
        y += h + yGap;

        updateBtn = createButton(x, y, 228, h, "Update Book");
        updateBtn.setBackground(new Color(30, 100, 200)); // blue
        updateBtn.setForeground(Color.WHITE);
        y += h + yGap;

        saveBtn = createButton(x, y, 228, h, "Save to File");
        saveBtn.setBackground(new Color(180, 60, 60));  // red
        saveBtn.setForeground(Color.WHITE);

        // --- Scrollable inventory view ---
        screen = new JTextArea();
        screen.setFont(font14);
        screen.setEditable(false);
        updateTextArea();

        JScrollPane jsp = new JScrollPane(screen);
        jsp.setBounds(255, 58, 450, 580);
        frame.add(jsp);

        frame.setVisible(true);
    }

    // ---- Helper factory methods ----

    public JLabel createLabel(int x, int y, int w, int h, String text) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, w, h);
        label.setFont(font14);
        label.setOpaque(true);
        label.setBackground(new Color(255, 255, 204));
        label.setForeground(Color.BLACK);
        frame.add(label);
        return label;
    }

    public JTextField createTextField(int x, int y, int w, int h, String text) {
        JTextField field = new JTextField(text);
        field.setBounds(x, y, w, h);
        field.setFont(font14);
        frame.add(field);
        return field;
    }

    public JButton createButton(int x, int y, int w, int h, String text) {
        JButton button = new JButton(text);
        button.setBounds(x, y, w, h);
        button.setFont(font14);
        button.setFocusPainted(false);
        button.addActionListener(this);
        frame.add(button);
        return button;
    }

    // ---- UI helpers ----

    public void updateTextArea() {
        screen.setText(inventory.toString());
    }

    /** Clears all input fields after an add or update. */
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        authorField.setText("");
        editionField.setText("");
        pagesField.setText("");
        languageField.setText("");
        priceField.setText("");
        quantityField.setText("");
        durationField.setText("");
        audioTypeField.setText("");
        bookTypeCombo.setSelectedIndex(0);
    }

    /** Reads common fields and validates they are not empty. Returns false if any are blank. */
    private boolean fieldsAreValid() {
        return !idField.getText().isEmpty()
            && !nameField.getText().isEmpty()
            && !authorField.getText().isEmpty()
            && !editionField.getText().isEmpty()
            && !pagesField.getText().isEmpty()
            && !languageField.getText().isEmpty()
            && !priceField.getText().isEmpty()
            && !quantityField.getText().isEmpty();
    }

    /** Builds a Book from the current form values. Caller must catch NumberFormatException. */
    private Book buildBookFromFields() {
        String id       = idField.getText().trim();
        String name     = nameField.getText().trim();
        String author   = authorField.getText().trim();
        String edition  = editionField.getText().trim();
        int pages       = Integer.parseInt(pagesField.getText().trim());
        String language = languageField.getText().trim();
        double price    = Double.parseDouble(priceField.getText().trim());
        double quantity = Double.parseDouble(quantityField.getText().trim());

        boolean isAudio = "Audio Book".equals(bookTypeCombo.getSelectedItem());
        if (isAudio) {
            double duration = Double.parseDouble(durationField.getText().trim());
            String audioFmt = audioTypeField.getText().trim();
            return new AudioBook(id, name, author, edition, pages, language, price, quantity, duration, audioFmt);
        } else {
            return new PhysicalBook(id, name, author, edition, pages, language, price, quantity, 0, 0, 0, 0);
        }
    }

    // ---- Event handling ----

    @Override
    public void actionPerformed(ActionEvent ae) {

        // ---- ADD ----
        if (ae.getSource() == addBtn) {
            if (!fieldsAreValid()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all required fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean isAudio = "Audio Book".equals(bookTypeCombo.getSelectedItem());
            if (isAudio && (durationField.getText().isEmpty() || audioTypeField.getText().isEmpty())) {
                JOptionPane.showMessageDialog(frame, "Please fill in Duration and Audio Format for an Audio Book.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Book book = buildBookFromFields();
                inventory.addBook(book);
                updateTextArea();
                JOptionPane.showMessageDialog(frame, "Book added successfully!");
                clearFields();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Invalid number: " + e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ---- UPDATE ----
        else if (ae.getSource() == updateBtn) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter the Book ID of the book you want to update.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int index = inventory.getIndexById(id);
            if (index == -1) {
                JOptionPane.showMessageDialog(frame, "No book found with ID: " + id, "Not Found", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!fieldsAreValid()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all required fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Book updatedBook = buildBookFromFields();
                inventory.setBook(index, updatedBook);
                updateTextArea();
                JOptionPane.showMessageDialog(frame, "Book updated successfully!");
                clearFields();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Invalid number: " + e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ---- SAVE ----
        else if (ae.getSource() == saveBtn) {
            int option = JOptionPane.showConfirmDialog(frame, "Are you sure you want to save all changes to file?", "Confirm Save", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                FileIO.writeInFile(inventory);
                JOptionPane.showMessageDialog(frame, "Inventory saved successfully!");
            }
        }
    }
}