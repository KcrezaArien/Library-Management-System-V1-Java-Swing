import java.awt.*;
import javax.swing.*;

public class HistoryPanel extends JPanel {
    
    private LibraryMenu parent;

    public  HistoryPanel(LibraryMenu parent, Library library){
        
        this.parent = parent;

        setLayout(new GridBagLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setPreferredSize(new Dimension(450,500));
        contentPanel.setLayout(new BorderLayout(10,10));

        // Title
        JLabel title = new JLabel("Item History", JLabel.CENTER);
        title.setFont(new Font("Sans Serif", Font.BOLD,24));

        contentPanel.add(title,BorderLayout.NORTH);

        // History List
        JTextArea historyArea = new JTextArea();

        historyArea.setEditable(false);
        historyArea.setFont(new Font("Sans Serif", Font.PLAIN ,15));

        StringBuilder sb = new StringBuilder();

        for (Item i : library.getReturnedItems()){

            sb.append("Item: ")
              .append(i.name)
              .append("\n");

            sb.append("Type: ")
              .append(i.type)
              .append("\n");

            sb.append("Loaned: ")
              .append(i.dateLoaned)
              .append("\n");

            sb.append("Returned: ")
              .append(i.dateReturned)
              .append("\n");

            sb.append("-----------------------------\n");
        }

        if (sb.length() == 0){
            sb.append("No History yet.");
        }

        historyArea.setText(sb.toString());

        // Back
        JButton back = new JButton("Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(back);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(contentPanel);

        back.addActionListener(e -> parent.showPanel(
            new ShowItem(parent, library)
        ));

    }
}
