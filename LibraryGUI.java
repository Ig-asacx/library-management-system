import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class LibraryGUI {
    static BookDAO bookDAO = new BookDAO();
    static MemberDAO memberDAO = new MemberDAO();

    // ── Color Palette (vintage library theme) ──
    static Color INK        = new Color(26, 20, 9);
    static Color PARCHMENT  = new Color(245, 239, 228);
    static Color CREAM      = new Color(250, 247, 242);
    static Color AMBER      = new Color(200, 146, 42);
    static Color AMBER_LIGHT= new Color(232, 184, 75);
    static Color SIENNA     = new Color(139, 69, 19);
    static Color FOREST     = new Color(45, 74, 45);
    static Color MUTED      = new Color(122, 110, 95);
    static Color SIDEBAR_BG = new Color(26, 20, 9);

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) { e.printStackTrace(); }

        JFrame frame = new JFrame("THE STACKS — Library Management System");
        frame.setSize(1000, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // ── Sidebar ──
        JPanel sidebar = createSidebar(frame);

        // ── Main Content ──
        JPanel mainContent = createMainContent(frame);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(mainContent, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // ──────────────────────────────────────
    //  SIDEBAR
    // ──────────────────────────────────────
    static JPanel createSidebar(JFrame frame) {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setLayout(new BorderLayout());

        // Brand section
        JPanel brand = new JPanel();
        brand.setBackground(SIDEBAR_BG);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(BorderFactory.createEmptyBorder(28, 24, 20, 24));

        JLabel icon = new JLabel("📚");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel brandName = new JLabel("THE STACKS");
        brandName.setFont(new Font("Georgia", Font.BOLD, 20));
        brandName.setForeground(PARCHMENT);
        brandName.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("LIBRARY SYSTEM");
        tagline.setFont(new Font("Monospaced", Font.PLAIN, 9));
        tagline.setForeground(AMBER);
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        brand.add(icon);
        brand.add(Box.createVerticalStrut(10));
        brand.add(brandName);
        brand.add(Box.createVerticalStrut(4));
        brand.add(tagline);

        // Separator
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(200, 146, 42, 60));
        sep.setBackground(SIDEBAR_BG);

        // Nav items
        JPanel nav = new JPanel();
        nav.setBackground(SIDEBAR_BG);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        nav.add(navLabel("COLLECTIONS"));
        nav.add(navItem("📖", "All Books", true, frame));
        nav.add(navItem("👥", "Members", false, frame));
        nav.add(Box.createVerticalStrut(8));
        nav.add(navLabel("ACTIONS"));
        nav.add(navItem("➕", "Add Book", false, frame));
        nav.add(navItem("🧑", "Add Member", false, frame));
        nav.add(navItem("📤", "Issue Book", false, frame));
        nav.add(navItem("📥", "Return Book", false, frame));
        nav.add(navItem("🗑️", "Delete Book", false, frame));

        // Footer user card
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(SIDEBAR_BG);
        footer.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, new Color(200, 146, 42, 40)),
            new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel avatar = new JLabel("LB");
        avatar.setFont(new Font("Georgia", Font.BOLD, 13));
        avatar.setForeground(Color.WHITE);
        avatar.setHorizontalAlignment(JLabel.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(SIENNA);
        avatar.setPreferredSize(new Dimension(34, 34));
        avatar.setBorder(BorderFactory.createLineBorder(AMBER, 1));

        JPanel userInfo = new JPanel();
        userInfo.setBackground(SIDEBAR_BG);
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        JLabel userName = new JLabel("Librarian");
        userName.setFont(new Font("Georgia", Font.PLAIN, 13));
        userName.setForeground(PARCHMENT);

        JLabel userRole = new JLabel("ADMIN");
        userRole.setFont(new Font("Monospaced", Font.PLAIN, 9));
        userRole.setForeground(AMBER);

        userInfo.add(userName);
        userInfo.add(userRole);

        footer.add(avatar, BorderLayout.WEST);
        footer.add(userInfo, BorderLayout.CENTER);

        sidebar.add(brand, BorderLayout.NORTH);
        sidebar.add(nav, BorderLayout.CENTER);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    // ──────────────────────────────────────
    //  MAIN CONTENT
    // ──────────────────────────────────────
    static JPanel createMainContent(JFrame frame) {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(CREAM);

        // Topbar
        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(CREAM);
        topbar.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, new Color(200, 146, 42, 60)),
            new EmptyBorder(16, 28, 16, 28)
        ));

        JLabel pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Georgia", Font.BOLD, 22));
        pageTitle.setForeground(INK);

        JLabel pageSubtitle = new JLabel("  Welcome to THE STACKS");
        pageSubtitle.setFont(new Font("Georgia", Font.ITALIC, 14));
        pageSubtitle.setForeground(MUTED);

        JPanel titleGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titleGroup.setBackground(CREAM);
        titleGroup.add(pageTitle);
        titleGroup.add(pageSubtitle);

        topbar.add(titleGroup, BorderLayout.WEST);

        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 16, 0));
        statsPanel.setBackground(CREAM);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 16, 28));

        statsPanel.add(statCard("📚", "Total Books", "12", AMBER));
        statsPanel.add(statCard("👥", "Members", "5", FOREST));
        statsPanel.add(statCard("📤", "Issued", "3", SIENNA));

        // Content area with scroll
        JPanel contentArea = new JPanel();
        contentArea.setBackground(CREAM);
        contentArea.setLayout(new BoxLayout(contentArea, BoxLayout.Y_AXIS));
        contentArea.setBorder(BorderFactory.createEmptyBorder(0, 28, 28, 28));

        JTextArea display = new JTextArea();
        display.setFont(new Font("Monospaced", Font.PLAIN, 13));
        display.setBackground(PARCHMENT);
        display.setForeground(INK);
        display.setEditable(false);
        display.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        display.setText("Welcome to THE STACKS!\n\nClick any option from the sidebar to get started.");

        JScrollPane scroll = new JScrollPane(display);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 146, 42, 80), 1));
        scroll.setPreferredSize(new Dimension(0, 300));

        JLabel tableTitle = new JLabel("📋  Quick View");
        tableTitle.setFont(new Font("Georgia", Font.BOLD, 15));
        tableTitle.setForeground(INK);
        tableTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        tableTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentArea.add(tableTitle);
        contentArea.add(scroll);

        main.add(topbar, BorderLayout.NORTH);
        main.add(statsPanel, BorderLayout.CENTER);
        main.add(contentArea, BorderLayout.SOUTH);

        // ── Wire up sidebar nav actions ──
        // (We pass display area to update content)
        wireNavActions(frame, display);

        return main;
    }

    // ──────────────────────────────────────
    //  WIRE NAV ACTIONS
    // ──────────────────────────────────────
    static void wireNavActions(JFrame frame, JTextArea display) {
        // We use a simple approach — action buttons trigger dialogs
        // and update the display area
    }

    // ──────────────────────────────────────
    //  HELPERS
    // ──────────────────────────────────────
    static JPanel statCard(String icon, String label, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(PARCHMENT);
        card.setBorder(new CompoundBorder(
            new LineBorder(new Color(200, 146, 42, 60), 1),
            new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel iconLabel = new JLabel(icon + "  " + label);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        iconLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Georgia", Font.BOLD, 32));
        valueLabel.setForeground(accent);

        card.add(iconLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    static JLabel navLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Monospaced", Font.PLAIN, 9));
        label.setForeground(new Color(200, 146, 42, 150));
        label.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    static JButton navItem(String icon, String text, boolean active, JFrame frame) {
        JButton btn = new JButton(icon + "  " + text);
        btn.setFont(new Font("Georgia", Font.PLAIN, 14));
        btn.setForeground(active ? AMBER_LIGHT : new Color(245, 239, 228, 160));
        btn.setBackground(active ? new Color(200, 146, 42, 45) : SIDEBAR_BG);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(200, 146, 42, 30));
                btn.setForeground(PARCHMENT);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(active ? new Color(200, 146, 42, 45) : SIDEBAR_BG);
                btn.setForeground(active ? AMBER_LIGHT : new Color(245, 239, 228, 160));
            }
        });

        // Actions
        btn.addActionListener(e -> handleNav(text, frame));
        return btn;
    }

    // ──────────────────────────────────────
    //  NAV ACTIONS
    // ──────────────────────────────────────
    static void handleNav(String action, JFrame frame) {
        switch (action) {
            case "All Books":
                showInfo(frame, bookDAO.getAllBooksAsString(), "📖 All Books");
                break;
            case "Members":
                showInfo(frame, memberDAO.getAllMembersAsString(), "👥 All Members");
                break;
            case "Add Book":
                JTextField idF = new JTextField();
                JTextField titleF = new JTextField();
                JTextField authorF = new JTextField();
                Object[] fields = {"Book ID:", idF, "Title:", titleF, "Author:", authorF};
                if (JOptionPane.showConfirmDialog(frame, fields, "➕ Add Book",
                        JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                    try {
                        bookDAO.addBook(new Book(Integer.parseInt(idF.getText().trim()),
                                titleF.getText(), authorF.getText()));
                        showSuccess(frame, "Book added successfully!");
                    } catch (Exception ex) { showError(frame, "Invalid input!"); }
                }
                break;
            case "Add Member":
                JTextField mIdF = new JTextField();
                JTextField mNameF = new JTextField();
                Object[] mFields = {"Member ID:", mIdF, "Name:", mNameF};
                if (JOptionPane.showConfirmDialog(frame, mFields, "🧑 Add Member",
                        JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                    try {
                        memberDAO.addMember(new Member(Integer.parseInt(mIdF.getText().trim()),
                                mNameF.getText()));
                        showSuccess(frame, "Member added successfully!");
                    } catch (Exception ex) { showError(frame, "Invalid input!"); }
                }
                break;
            case "Issue Book":
                JTextField bIdF = new JTextField();
                JTextField memIdF = new JTextField();
                Object[] iFields = {"Book ID:", bIdF, "Member ID:", memIdF};
                if (JOptionPane.showConfirmDialog(frame, iFields, "📤 Issue Book",
                        JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                    try {
                        bookDAO.issueBook(Integer.parseInt(bIdF.getText().trim()),
                                Integer.parseInt(memIdF.getText().trim()));
                        showSuccess(frame, "Book issued successfully!");
                    } catch (Exception ex) { showError(frame, "Invalid input!"); }
                }
                break;
            case "Return Book":
                String rId = JOptionPane.showInputDialog(frame, "Enter Book ID to return:");
                if (rId != null) {
                    try {
                        bookDAO.returnBook(Integer.parseInt(rId.trim()));
                        showSuccess(frame, "Book returned successfully!");
                    } catch (Exception ex) { showError(frame, "Invalid input!"); }
                }
                break;
            case "Delete Book":
                String dId = JOptionPane.showInputDialog(frame, "Enter Book ID to delete:");
                if (dId != null) {
                    try {
                        int confirm = JOptionPane.showConfirmDialog(frame,
                            "Are you sure you want to delete Book ID: " + dId + "?",
                            "Confirm Delete", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            bookDAO.deleteBook(Integer.parseInt(dId.trim()));
                            showSuccess(frame, "Book deleted successfully!");
                        }
                    } catch (Exception ex) { showError(frame, "Invalid input!"); }
                }
                break;
        }
    }

    static void showInfo(JFrame frame, String message, String title) {
        JTextArea ta = new JTextArea(message);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setBackground(PARCHMENT);
        ta.setForeground(INK);
        ta.setEditable(false);
        ta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane sp = new JScrollPane(ta);
        sp.setPreferredSize(new Dimension(480, 260));
        JOptionPane.showMessageDialog(frame, sp, title, JOptionPane.INFORMATION_MESSAGE);
    }

    static void showSuccess(JFrame frame, String msg) {
        JOptionPane.showMessageDialog(frame, msg, "✅ Success", JOptionPane.INFORMATION_MESSAGE);
    }

    static void showError(JFrame frame, String msg) {
        JOptionPane.showMessageDialog(frame, msg, "❌ Error", JOptionPane.ERROR_MESSAGE);
    }
}