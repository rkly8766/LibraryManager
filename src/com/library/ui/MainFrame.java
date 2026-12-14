package com.library.ui;
import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.service.Library;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.net.URL;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    // lib shows data this part shows it
    private Library library = new Library();

    private JTextField titleField = new JTextField();
    private JTextField authorField = new JTextField();
    private JTextField yearField = new JTextField();
    private JComboBox<String> genreBox = new JComboBox<>(new String[] {
            "Fiction", "Non-fiction", "Fantasy", "Mystery", "Science", "History", "Other"
    });

    private JTextField searchField = new JTextField(20);

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextArea detailsArea = new JTextArea("Select a book to see its details.");
    private JLabel statusLabel = new JLabel();

    public MainFrame() {
        setTitle("Personal Library Manager");
        ImageIcon iconImage = loadImage("icon.png", 64, 64);
        if (iconImage != null) {
            setIconImage(iconImage.getImage());
        }
        setSize(1180, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Theme.BG);
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 10));
        setLayout(new BorderLayout(10, 10));

        add(buildBanner(), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildCenterPanel(), BorderLayout.CENTER);
        add(buildDetailsPanel(), BorderLayout.EAST);
        add(buildStatusBar(), BorderLayout.SOUTH);

        refreshTable();
    }

    // window build

    private JPanel buildBanner() {
        JLabel title = new JLabel("<html>THE PALE MOON<br>ARCHIVE<br>"
                + "<span style='font-size:11px'>Personal Library Manager</span></html>");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(Theme.ACCENT);
        title.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        JPanel banner = new JPanel(new BorderLayout());
        banner.add(title, BorderLayout.WEST);
        banner.add(makeImageLabel("banner.png", 840, 130, ""), BorderLayout.CENTER);
        return banner;
    }

    private JPanel buildSidebar() {
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton clearFormButton = new JButton("Clear Form");

        styleButton(addButton, Theme.ACCENT_DARK);
        styleButton(updateButton, Theme.ACCENT_DARK);
        styleButton(deleteButton, Theme.DANGER);
        styleButton(borrowButton, Theme.ACCENT_DARK);
        styleButton(returnButton, Theme.ACCENT_DARK);
        styleButton(clearFormButton, Theme.PANEL);

        addButton.addActionListener(e -> addBook());
        updateButton.addActionListener(e -> updateBook());
        deleteButton.addActionListener(e -> deleteBook());
        borrowButton.addActionListener(e -> borrowBook());
        returnButton.addActionListener(e -> returnBook());
        clearFormButton.addActionListener(e -> clearForm());

        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(clearFormButton);

        JPanel buttonHolder = new JPanel(new BorderLayout());
        buttonHolder.add(buttonPanel, BorderLayout.NORTH);

        JPanel sidebar = new JPanel(new BorderLayout(0, 10));
        sidebar.add(makeImageLabel("cover.png", 210, 315, "Cover"), BorderLayout.NORTH);
        sidebar.add(buttonHolder, BorderLayout.CENTER);
        return sidebar;
    }

    private JPanel buildCenterPanel() {
        // form (gridlayout)
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(makeBorder("Book Details"));
        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreBox);

        // sbar (flowlayout)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton searchButton = new JButton("Search");
        JButton clearSearchButton = new JButton("Clear");
        styleButton(searchButton, Theme.ACCENT_DARK);
        styleButton(clearSearchButton, Theme.PANEL);
        searchPanel.add(new JLabel("Search (title or author):"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearSearchButton);

        searchButton.addActionListener(e -> refreshTable());
        searchField.addActionListener(e -> refreshTable());
        clearSearchButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(buildTablePanel(), BorderLayout.CENTER);
        return centerPanel;
    }

    private JScrollPane buildTablePanel() {
        String[] columns = {"ID", "Title", "Author", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null); // cells can't be typed into
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true); // click a column header to sort
        table.setRowHeight(24);
        table.getColumnModel().getColumn(0).setPreferredWidth(35);
        table.getColumnModel().getColumn(3).setPreferredWidth(55);
        table.getColumnModel().getColumn(5).setPreferredWidth(80);

        // selecting row fills form and details panel
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelection();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Theme.ACCENT_DARK));
        return scrollPane;
    }

    private JPanel buildDetailsPanel() {
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setMargin(new java.awt.Insets(8, 8, 8, 8));

        JScrollPane textScroll = new JScrollPane(detailsArea);
        textScroll.setBorder(makeBorder("Selected Item"));

        JPanel detailsPanel = new JPanel(new BorderLayout(0, 10));
        detailsPanel.add(makeImageLabel("scene.png", 290, 193, "Scene"), BorderLayout.NORTH);
        detailsPanel.add(textScroll, BorderLayout.CENTER);
        return detailsPanel;
    }

    private JPanel buildStatusBar() {
        statusLabel.setForeground(Theme.ACCENT);
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.add(statusLabel);
        return statusBar;
    }

    // button actions

    private void addBook() {
        int year = validateForm();
        if (year == -1) {
            return;
        }
        try {
            Book book = new Book(library.getNextId(), titleField.getText(), year,
                    authorField.getText(), (String) genreBox.getSelectedItem());
            library.add(book);
            refreshTable();
            clearForm();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void updateBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int year = validateForm();
        if (year == -1) {
            return;
        }
        try {
            library.update(item.getId(), titleField.getText(), authorField.getText(),
                    year, (String) genreBox.getSelectedItem());
            refreshTable();
            clearForm();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void deleteBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Delete \"" + item.getTitle() + "\"?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            library.remove(item.getId());
            refreshTable();
            clearForm();
        }
    }

    private void borrowBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (item.isBorrowed()) {
            showError(item.getTitle() + " is already borrowed by " + item.getBorrowerName() + ".");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) {
            return; // the user pressed Cancel
        }
        try {
            item.borrow(name);
            refreshTable();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void returnBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.isBorrowed()) {
            showError(item.getTitle() + " is not borrowed.");
            return;
        }
        item.returnItem();
        refreshTable();
    }

    //helpers

    // Fills table from lib, using whatever  typed in the search box
    private void refreshTable() {
        tableModel.setRowCount(0);
        ArrayList<LibraryItem> list = library.search(searchField.getText());
        for (LibraryItem item : list) {
            String author = "-";
            String genre = "-";
            if (item instanceof Book) {
                Book book = (Book) item;
                author = book.getAuthor();
                genre = book.getGenre();
            }
            tableModel.addRow(new Object[] {
                    item.getId(), item.getTitle(), author, item.getYear(), genre, item.getStatus()
            });
        }
        updateStatusBar(list.size());
    }

    private void updateStatusBar(int shown) {
        ArrayList<LibraryItem> all = library.getAll();
        int borrowed = 0;
        for (LibraryItem item : all) {
            if (item.isBorrowed()) {
                borrowed++;
            }
        }
        statusLabel.setText("Showing " + shown + " of " + all.size()
                + " items  |  " + borrowed + " borrowed");
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int id = (Integer) table.getValueAt(row, 0);
        return library.findById(id);
    }

    // getDetails() runs the book or mag vers
    private void showSelection() {
        int row = table.getSelectedRow();
        if (row == -1) {
            detailsArea.setText("Select a book to see its details.");
            return;
        }
        int id = (Integer) table.getValueAt(row, 0);
        LibraryItem item = library.findById(id);
        detailsArea.setText(item.getDetails());

        if (item instanceof Book) {
            Book book = (Book) item;
            titleField.setText(book.getTitle());
            authorField.setText(book.getAuthor());
            yearField.setText(String.valueOf(book.getYear()));
            genreBox.setSelectedItem(book.getGenre());
        }
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
        table.clearSelection();
    }

    // check valid
    private int validateForm() {
        if (titleField.getText().trim().isEmpty()) {
            showError("Title cannot be empty.");
            return -1;
        }
        if (authorField.getText().trim().isEmpty()) {
            showError("Author cannot be empty.");
            return -1;
        }
        int year;
        try {
            year = Integer.parseInt(yearField.getText().trim());
        } catch (NumberFormatException ex) {
            showError("Year must be a whole number.");
            return -1;
        }
        if (!LibraryItem.isValidYear(year)) {
            showError("Year must be between " + LibraryItem.MIN_YEAR
                    + " and " + LibraryItem.getCurrentYear() + ".");
            return -1;
        }
        return year;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // loox

    private void styleButton(JButton button, Color background) {
        button.setBackground(background);
        button.setForeground(Theme.TEXT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Theme.ACCENT_DARK));
    }

    private TitledBorder makeBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Theme.ACCENT_DARK), title);
        border.setTitleColor(Theme.ACCENT);
        return border;
    }

    // loads img from src images null if none so it doesnt crash
    private ImageIcon loadImage(String fileName, int width, int height) {
        URL url = getClass().getResource("/images/" + fileName);
        if (url == null) {
            return null;
        }
        Image image = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }

    private JLabel makeImageLabel(String fileName, int width, int height, String fallbackText) {
        ImageIcon icon = loadImage(fileName, width, height);
        JLabel label;
        if (icon == null) {
            label = new JLabel(fallbackText, SwingConstants.CENTER);
            label.setPreferredSize(new Dimension(width, height));
            label.setBorder(BorderFactory.createLineBorder(Theme.ACCENT_DARK));
        } else {
            label = new JLabel(icon);
        }
        return label;
    }
}
