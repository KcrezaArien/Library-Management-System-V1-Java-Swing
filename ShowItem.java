import java.awt.*;
import javax.swing.*;

public class ShowItem extends JPanel {

    private LibraryMenu parent;

    public ShowItem (LibraryMenu parent, Library library){

        setLayout(new GridBagLayout());

        // Main Content

        JPanel contentPanel = new JPanel();
        contentPanel.setPreferredSize(new Dimension(450,350));
        contentPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Library Items",JLabel.CENTER);
        title.setFont(new Font("Sans Serif", Font.BOLD,24));
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        contentPanel.add(title,gbc);

        // Available Items
        JLabel availableLabel = new JLabel(
                "Available Items: " + library.getAvailableItems().size()
        );

        JButton showAvailable = new JButton("Show Available Items");
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;

        contentPanel.add(availableLabel, gbc);

        gbc.gridx = 1;

        contentPanel.add(showAvailable, gbc);
        
        // Loaned Items
        JLabel loanedLabel = new JLabel(
                "On Loan: " + library.getLoanedCount()
        );

        JButton showLoaned = new JButton("Show Loaned Items");
        
        gbc.gridx = 0;
        gbc.gridy = 2;

        contentPanel.add(loanedLabel, gbc);

        gbc.gridx = 1;

        contentPanel.add(showLoaned, gbc);

        // History Button
        JButton history = new JButton("History");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        contentPanel.add(history, gbc);

        // Back Button
        JButton back = new JButton("Back");
        
        gbc.gridy = 4;

        contentPanel.add(back, gbc);

        add(contentPanel);

        showAvailable.addActionListener(e-> {
            StringBuilder sb = new StringBuilder();

            for(Item i : library.getAvailableItems()){

                sb.append(i.name)
                  .append("-")
                  .append(i.type)
                  .append("\n");
            }

            if (sb.length() == 0){
                sb.append("No available items.");
            }

            JOptionPane.showMessageDialog(this, sb.toString());
        });

        showLoaned.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();

            for (Item i : library.getLoanedItems()) {
                sb.append(i.name)
                  .append(" - ")
                  .append(i.type)
                  .append(" - ")
                  .append(i.dateLoaned)
                  .append("\n");
            }

            if (sb.length() == 0){
                sb.append("No loaned items.");
            }

            JOptionPane.showMessageDialog(this, sb.toString());
        });

        // History 

        history.addActionListener(e->{

            parent.showPanel(new HistoryPanel(parent,library));
        });
        
        // Show home
        back.addActionListener(e-> parent.showHome());
       
    }
    
}
