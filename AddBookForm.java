import java.awt.*;
import javax.swing.*;

public class AddBookForm extends JPanel {

    private LibraryMenu parent;
    private Library library;

    JTextField isbnField, titleField, 
    authorField, datePublishField, publisherField;

    JComboBox langBox, genreBox, typeBox;
    
    String [] langStrings = {"Select","EN", "IT", "FR", "ES", "DE","RU","PT"};
    String [] genreStrings = {"Select","Romance","Fantasy", "Sci-Fi","Thriller/Suspence","Mystery/Crime","Historical","YA","Non-Fiction","Classics"};
    String [] typeStrings = {"Select","Paperback","Hardback","Ebook"};

    public AddBookForm(LibraryMenu parent, Library library){
        this.parent = parent;
        this.library = library;

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        isbnField = new JTextField(30);
        titleField = new JTextField(30);
        authorField = new JTextField(30);
        datePublishField = new JTextField(30);
        publisherField = new JTextField(30);  

        // title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel label = new JLabel("Add a Book");
        label.setFont(new Font("Sans Serif", Font.BOLD, 20));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        add(label, gbc);

        gbc.gridwidth = 1; // reset

        // row 1 - isbn
        gbc.gridx = 0;
        gbc.gridy = 1;
        add (new JLabel("ISBN: "),gbc);

        gbc.gridx = 1;
        add(isbnField,gbc);

        // row 2 - title
        gbc.gridx = 0;
        gbc.gridy = 2;
        add (new JLabel("Title: "),gbc);

        gbc.gridx = 1;
        add(titleField,gbc);

        // row 3 - author
        gbc.gridx = 0;
        gbc.gridy = 3;
        add (new JLabel("Author: "),gbc); 

        gbc.gridx = 1;
        add(authorField,gbc);

        // row 4 - date of publish
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Date of Publish: "),gbc);

        gbc.gridx = 1;
        add(datePublishField,gbc);

        // row 5 - publisher
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(new JLabel("Publisher: "),gbc);

        gbc.gridx = 1;
        add(publisherField,gbc);

        // row 6 - Drop down menu for Languages
        gbc.gridx = 0;
        gbc.gridy = 6;
        add(new JLabel("Language: "),gbc);

        gbc.gridx = 1;
        langBox = new JComboBox<>(langStrings);
        add(langBox,gbc);

        // row 7 - Drop down menu for Genres
        gbc.gridx = 0;
        gbc.gridy = 7;
        add(new JLabel("Genre: "),gbc);

        gbc.gridx = 1;
        genreBox = new JComboBox<>(genreStrings);
        add(genreBox,gbc);

        // row 8 - Drop down menu for Type
        gbc.gridx = 0;
        gbc.gridy = 8;
        add(new JLabel("Type: "),gbc);

        gbc.gridx = 1;
        typeBox = new JComboBox<>(typeStrings);
        add(typeBox,gbc);

        // row 9 - Buttons
        JButton submit = new JButton("Add Book");
        JButton back = new JButton("Back");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submit);
        buttonPanel.add(back);

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        add(buttonPanel,gbc);

        submit.addActionListener(e -> {
            String isbn = isbnField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            String lang = (String) langBox.getSelectedItem();
            String genre = (String) genreBox.getSelectedItem();
            String type = (String) typeBox.getSelectedItem();

            // Add book to the library
            Item item = new Item(title, "Book");
            library.addItem(item);

            JOptionPane.showMessageDialog(this, 
            "Book Added: \n" + title + 
            "\nAuthor: " + author +
            "\nLanguage: " + lang +
            "\nGenre: " + genre + 
            "\nType: " + type + 
            "\nISBN: " + isbn);
    });

        back.addActionListener(e -> parent.showHome());

    }
    
}