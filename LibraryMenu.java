import javax.swing.*;
import java.awt.*;

public class LibraryMenu extends JFrame {

    JPanel mainPanel;
    Library library = new Library();

    public LibraryMenu(){
        setTitle("Library Menu");
        setSize(800,800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Main Panel for the background picture
        mainPanel = new BackgroundPanel("book-coffee.png");
        add(mainPanel);

        showHome(); // load home screen

        // Create a menu bar
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Menu");
        JMenu help = new JMenu("Help");

        // Create menu items
        JMenuItem addBook = new JMenuItem("Add a Book");
        JMenuItem addItem = new JMenuItem("Add an Item");
        JMenuItem loanItem = new JMenuItem("Loan an Item");
        JMenuItem returnItem = new JMenuItem("Return an Item");
        JMenuItem showItems = new JMenuItem("Show Available Items");

        // Add items to menu
        menu.add(addBook);
        menu.add(addItem);
        menu.add(loanItem);
        menu.add(returnItem);
        menu.add(showItems);

        // Create Help items
        JMenuItem oracle = new JMenuItem("See Oracle Notes");
        JMenuItem aboutItem = new JMenuItem("About");

        help.add(oracle);
        help.add(aboutItem);

        // Add menu to the menu bar
        menuBar.add(menu);
        menuBar.add(help);

        // Set menu bar to frame
        setJMenuBar(menuBar);

        
        // Action Listeners
        addBook.addActionListener(e -> showPanel(new AddBookForm(this, library)));
        addItem.addActionListener(e -> showPanel(new AddItemForm(this,library)));
        loanItem.addActionListener(e -> showPanel(new LoanItemForm(this, library)));
        returnItem.addActionListener(e -> showPanel(new ReturnItemForm(this,library)));
        showItems.addActionListener(e -> showPanel(new ShowItem(this,library)));

        // Oracle Website
        oracle.addActionListener(e ->{
            try{
                Desktop.getDesktop().browse(new java.net.URI("https://docs.oracle.com/javase/tutorial/"));
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this, "Cannot open Oracle documentation notes.");
            }
        });


        // Help - About section (pop up window)
        aboutItem.addActionListener(e -> { 
        JOptionPane.showMessageDialog(this,
        "Library Management System\n\n" +
        "Version 1.0\n\n" +
        "Manage books and items easily.\n\n" +
        "Developed by: Kcreza Arien\n" +
        "Built with Java Swing",
        "About",
        JOptionPane.INFORMATION_MESSAGE
    );
});

        setVisible(true);
    }
        public void showHome(){
        mainPanel.removeAll();

        // Create a label (welcome screen)
        JLabel label = new JLabel("Welcome to the Library Menu", JLabel.CENTER);
        label.setFont(new Font("Sans Serif", Font.BOLD, 30));
        label.setForeground(Color.WHITE);

        mainPanel.add(label);
        mainPanel.revalidate();
        mainPanel.repaint();
        }

        public void showPanel(JPanel panel){
            mainPanel.removeAll();
            mainPanel.add(panel);
            mainPanel.revalidate();
            mainPanel.repaint();
        }

    public static void main(String[] args) {
        new LibraryMenu();
    }
}