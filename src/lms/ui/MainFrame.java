
package lms.ui;

import lms.service.Library;
import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Library library;
    private final DefaultTableModel tableModel;
    private final JTable itemsTable;

    public MainFrame(Library library) {

        this.library = library;

        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JLabel heading = new JLabel(
                "Library Management System",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        String[] columns = {
                "ID", "Title", "Type", "Detail", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        itemsTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(itemsTable);
        add(scrollPane, BorderLayout.CENTER);


        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 6, 8)
        );

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Add New Item")
        );

        JComboBox<String> typeComboBox = new JComboBox<>(
                new String[]{"Book", "DVD", "Magazine"}
        );

        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField detailField = new JTextField();

        JButton addItemButton = new JButton("Add Item");

        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeComboBox);

        formPanel.add(new JLabel("ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Detail:"));
        formPanel.add(detailField);

        formPanel.add(new JLabel(""));
        formPanel.add(addItemButton);

        JPanel westWrapper = new JPanel(new BorderLayout());
        westWrapper.add(formPanel, BorderLayout.NORTH);

        add(westWrapper, BorderLayout.WEST);


        JPanel southPanel = new JPanel(new BorderLayout());

        JLabel statusLabel = new JLabel("Ready");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        southPanel.add(statusLabel, BorderLayout.WEST);
        southPanel.add(buttonPanel, BorderLayout.EAST);

        add(southPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (LibraryItem item : library.getItems()) {

            String type = "";
            String detail = "";

            if (item instanceof Book book) {
                type = "Book";
                detail = book.getAuthor();

            } else if (item instanceof DVD dvd) {
                type = "DVD";
                detail = dvd.getDurationMinutes() + " min";

            } else if (item instanceof Magazine magazine) {
                type = "Magazine";
                detail = "Issue " + magazine.getIssueNumber();
            }

            String status = item.isBorrowed()
                    ? "Borrowed"
                    : "Available";

            Object[] row = {
                    item.getId(),
                    item.getTitle(),
                    type,
                    detail,
                    status
            };

            tableModel.addRow(row);
        }
    }
}
