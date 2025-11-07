import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class App extends JFrame {

    JTable table;
    DefaultTableModel model;

    JTextField txtTitle, txtAuthor, txtPublisher, txtYear, txtISBN, txtQty;

    public App() {
        setTitle("Library Management System");
        setSize(900, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== TABLE SETUP =====
        model = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Publisher", "Year", "ISBN", "Qty"}, 0);
        table = new JTable(model);
        JScrollPane pane = new JScrollPane(table);
        add(pane, BorderLayout.CENTER);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(2, 7, 5, 5));

        txtTitle = new JTextField(); formPanel.add(new JLabel("Title:")); formPanel.add(txtTitle);
        txtAuthor = new JTextField(); formPanel.add(new JLabel("Author:")); formPanel.add(txtAuthor);
        txtPublisher = new JTextField(); formPanel.add(new JLabel("Publisher:")); formPanel.add(txtPublisher);
        txtYear = new JTextField(); formPanel.add(new JLabel("Year:")); formPanel.add(txtYear);
        txtISBN = new JTextField(); formPanel.add(new JLabel("ISBN:")); formPanel.add(txtISBN);
        txtQty = new JTextField(); formPanel.add(new JLabel("Qty:")); formPanel.add(txtQty);

        add(formPanel, BorderLayout.NORTH);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnSearch);

        add(btnPanel, BorderLayout.SOUTH);

        // ===== BUTTON ACTIONS =====
        btnAdd.addActionListener(e -> addBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnSearch.addActionListener(e -> searchBook());

        // Load data initially
        loadBooks();

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int selectedRow = table.getSelectedRow();
                txtTitle.setText(model.getValueAt(selectedRow, 1).toString());
                txtAuthor.setText(model.getValueAt(selectedRow, 2).toString());
                txtPublisher.setText(model.getValueAt(selectedRow, 3).toString());
                txtYear.setText(model.getValueAt(selectedRow, 4).toString());
                txtISBN.setText(model.getValueAt(selectedRow, 5).toString());
                txtQty.setText(model.getValueAt(selectedRow, 6).toString());
            }
        });

        setVisible(true);
    }

    // ✅ Load all book records
    private void loadBooks() {
        model.setRowCount(0); // Clear existing rows

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM books")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("publisher"),
                        rs.getInt("year_published"),
                        rs.getString("isbn"),
                        rs.getInt("quantity")
                });
            }

        } catch (Exception e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    // ✅ Add Book
    private void addBook() {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT INTO books (title, author, publisher, year_published, isbn, quantity) VALUES (?, ?, ?, ?, ?, ?)")) {

            pstmt.setString(1, txtTitle.getText());
            pstmt.setString(2, txtAuthor.getText());
            pstmt.setString(3, txtPublisher.getText());
            pstmt.setInt(4, Integer.parseInt(txtYear.getText()));
            pstmt.setString(5, txtISBN.getText());
            pstmt.setInt(6, Integer.parseInt(txtQty.getText()));

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, " Book added successfully!");
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error adding book: " + e.getMessage());
        }
    }

    // ✅ Update Book
    private void updateBook() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, " Select a book to update!");
            return;
        }

        int id = (int) model.getValueAt(selected, 0);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                     "UPDATE books SET title=?, author=?, publisher=?, year_published=?, isbn=?, quantity=? WHERE id=?")) {

            pstmt.setString(1, txtTitle.getText());
            pstmt.setString(2, txtAuthor.getText());
            pstmt.setString(3, txtPublisher.getText());
            pstmt.setInt(4, Integer.parseInt(txtYear.getText()));
            pstmt.setString(5, txtISBN.getText());
            pstmt.setInt(6, Integer.parseInt(txtQty.getText()));
            pstmt.setInt(7, id);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, " Updated Successfully!");
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Update Error: " + e.getMessage());
        }
    }

    // ✅ Delete Book
    private void deleteBook() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "❗ Select a book to delete!");
            return;
        }

        int id = (int) model.getValueAt(selected, 0);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM books WHERE id=?")) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "🗑 Book deleted!");
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Delete Error: " + e.getMessage());
        }
    }

    // ✅ Search Book (search by title)
    private void searchBook() {
        String keyword = JOptionPane.showInputDialog(this, "Enter Title to Search:");

        if (keyword == null || keyword.trim().isEmpty()) return;

        model.setRowCount(0);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM books WHERE title LIKE ?")) {

            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"), rs.getString("title"), rs.getString("author"),
                    rs.getString("publisher"), rs.getInt("year_published"),
                    rs.getString("isbn"), rs.getInt("quantity")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Search Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new App();
    }
}
