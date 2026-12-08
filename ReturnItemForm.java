import javax.swing.*;
import java.awt.*;

public class ReturnItemForm extends JPanel {

    private LibraryMenu parent;
    private Library library;

    JLabel label;

    JTextField itemnameField, itemcodeField;

    JComboBox itemtypeBox;

    String [] itemtypeStrings = {"Select", "Book","Newspaper/Magazine", "Toys","DVD"};

    
    public ReturnItemForm(LibraryMenu parent, Library library){
        this.parent = parent;
        this.library = library;

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        itemnameField = new JTextField(20);
        itemcodeField = new JTextField(20);

        // title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel label = new JLabel("Return Item");
        label.setFont(new Font("Sans Serif", Font.BOLD, 20));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        add(label, gbc);

        gbc.gridwidth = 1; // reset

        // row 1 - item type drop down menu
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Item type: "),gbc);

        gbc.gridx = 1;
        itemtypeBox = new JComboBox<>(itemtypeStrings);
        add(itemtypeBox,gbc);

        // row 2 - item name (text field)
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Item name: "),gbc);

        gbc.gridx = 1;
        add(itemnameField,gbc);

        // row 3 - item code
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Item code: "),gbc);

        gbc.gridx = 1;
        add(itemcodeField,gbc);

        // row 4 - Buttons
        JButton submit = new JButton("Return Item");
        JButton back = new JButton("Back");
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submit);
        buttonPanel.add(back);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(buttonPanel,gbc);

        submit.addActionListener(e -> {
            String type = (String) itemtypeBox.getSelectedItem();
            String name = itemnameField.getText();
            String code = itemcodeField.getText();

            String date = java.time.LocalDate.now().toString();
            library.returnItems(name, date);
            
            System.out.println("History count: " + library.getReturnedItems().size());

            
            JOptionPane.showMessageDialog(this, 
                "Item Returned: \n" + type + 
                "\nItem name: " + name + 
                "\nItem code: " + code);
        });


        back.addActionListener(e -> parent.showHome());
    }
    
}
