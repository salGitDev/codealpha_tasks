import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class MainFrame extends JFrame {

    private User user;
    private Market market;

    private JLabel balanceLabel;

    private JTable marketTable;
    private JTable portfolioTable;

    private DefaultTableModel marketModel;
    private DefaultTableModel portfolioModel;

    public MainFrame(User user, Market market) {

        this.user = user;
        this.market = market;
           setTitle("CodeAlpha Stock Trading Simulator");
        /*setSize(900, 500);*/
        setSize(850, 550);
        setResizable(false);
        /*setSize(900, 500);*/
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        /*CodeAlpha logo use here */
        ImageIcon logo = new ImageIcon("assets/logo.png");
        setIconImage(logo.getImage());
        /*CodeAlpha logo use here */

        initializeUI();

        setVisible(true);
    }

     private void initializeUI() {

        /*JPanel mainPanel = new JPanel(new BorderLayout());*/
        JPanel mainPanel = new JPanel(new BorderLayout(15,15));
        mainPanel.setBorder(
        BorderFactory.createEmptyBorder(15,15,15,15)
         );
        /*JPanel mainPanel = new JPanel(new BorderLayout());*/

        JPanel topPanel = new JPanel();

topPanel.setLayout(
        new BoxLayout(
                topPanel,
                BoxLayout.Y_AXIS
        )
);

        /* 
        JLabel title = new JLabel(
                "CodeAlpha Java Programming Stock Trading Simulator",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        Code replaced below
        */
       ImageIcon logo = new ImageIcon("assets/logo.png");

Image scaledLogo = logo.getImage().getScaledInstance(
        45,
        45,
        Image.SCALE_SMOOTH
);

JLabel logoLabel =
        new JLabel(new ImageIcon(scaledLogo));

JLabel title = new JLabel(
        "CodeAlpha Stock Trading Simulator"
);

title.setFont(new Font("Arial", Font.BOLD, 24));

JPanel titlePanel = new JPanel(
        new FlowLayout(FlowLayout.CENTER, 10, 5)
);

titlePanel.add(logoLabel);
titlePanel.add(title);
       /*code above is a new one */

       JLabel welcome = new JLabel(
        "Welcome " + user.getName()
);

welcome.setFont(
        new Font("Arial", Font.BOLD, 18)
);

welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

       balanceLabel = new JLabel(
        "Current Balance: $" +
String.format("%,.2f", user.getBalance())
);

balanceLabel.setFont(
        new Font("Arial", Font.BOLD, 18)
);

balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        /*topPanel.add(title); replaced below*/
        topPanel.add(Box.createVerticalStrut(5));
       topPanel.add(titlePanel);

topPanel.add(Box.createVerticalStrut(10));

topPanel.add(welcome);

topPanel.add(Box.createVerticalStrut(5));

topPanel.add(balanceLabel);

topPanel.add(Box.createVerticalStrut(10));

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1,2,20,20));

        marketModel = new DefaultTableModel();
        marketModel.addColumn("Symbol");
        marketModel.addColumn("Name");
        marketModel.addColumn("Price");

        /*marketTable = new JTable(marketModel);

        JScrollPane marketScroll = new JScrollPane(marketTable);

        portfolioModel = new DefaultTableModel();
        portfolioModel.addColumn("Symbol");
        portfolioModel.addColumn("Shares");

        portfolioTable = new JTable(portfolioModel);

        JScrollPane portfolioScroll = new JScrollPane(portfolioTable);*/
        marketTable = new JTable(marketModel);

marketTable.setRowHeight(28);

marketTable.setFont(
        new Font("Arial", Font.PLAIN, 13)
);

marketTable.getTableHeader().setFont(
        new Font("Arial", Font.BOLD, 14)
);

JScrollPane marketScroll =
        new JScrollPane(marketTable);

portfolioModel = new DefaultTableModel();

portfolioModel.addColumn("Symbol");
portfolioModel.addColumn("Shares");

portfolioTable = new JTable(portfolioModel);

portfolioTable.setRowHeight(28);

portfolioTable.setFont(
        new Font("Arial", Font.PLAIN, 13)
);

portfolioTable.getTableHeader().setFont(
        new Font("Arial", Font.BOLD, 14)
);

JScrollPane portfolioScroll = new JScrollPane(portfolioTable);
        /*New code ends here */

        centerPanel.add(marketScroll);
        centerPanel.add(portfolioScroll);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        /*Buttons declear and designs */
       JButton buyButton = new JButton("BUY");
JButton sellButton = new JButton("SELL");
JButton refreshButton = new JButton("REFRESH");

buyButton.setBackground(new Color(46, 204, 113));
sellButton.setBackground(new Color(52, 152, 219));
refreshButton.setBackground(new Color(231, 76, 60));

buyButton.setForeground(Color.WHITE);
sellButton.setForeground(Color.WHITE);
refreshButton.setForeground(Color.WHITE);
/*Button border Radii */
buyButton.setBorder(
    BorderFactory.createEmptyBorder(10,20,10,20)
);

sellButton.setBorder(
    BorderFactory.createEmptyBorder(10,20,10,20)
);

refreshButton.setBorder(
    BorderFactory.createEmptyBorder(10,20,10,20)
);


buyButton.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);

sellButton.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);

refreshButton.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);
/*Button border Radii */
buyButton.setFocusPainted(false);
sellButton.setFocusPainted(false);
refreshButton.setFocusPainted(false);


buyButton.setFont(new Font("Arial", Font.BOLD, 14));
sellButton.setFont(new Font("Arial", Font.BOLD, 14));
refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        /*Buttons declear and designs */

        buttonPanel.add(buyButton);
        buttonPanel.add(sellButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadMarketData();
        loadPortfolioData();

         buyButton.addActionListener(e -> buyStock());

        sellButton.addActionListener(e -> sellStock());

        refreshButton.addActionListener(e -> {
            market.simulateMarketChange();
            loadMarketData();
        });
    }

    private void loadMarketData() {

        marketModel.setRowCount(0);

        for (Stock stock : market.getStocks()) {

            marketModel.addRow(new Object[]{
                    stock.getSymbol(),
                    stock.getName(),
                    "$" + String.format("%.2f", stock.getPrice())
            });
        }
    }

    private void loadPortfolioData() {

        portfolioModel.setRowCount(0);

        for (Map.Entry<String, Integer> entry :
                user.getPortfolio().entrySet()) {

            portfolioModel.addRow(new Object[]{
                    entry.getKey(),
                    entry.getValue()
            });
        }

        balanceLabel.setText(
    "Current Balance: $" +
    String.format("%,.2f", user.getBalance())
);
    }

     private void buyStock() {

        int selectedRow = marketTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a stock first!");
            return;
        }

        String symbol =
                marketModel.getValueAt(selectedRow, 0).toString();

        String quantityInput = JOptionPane.showInputDialog(
                this,
                "Enter quantity to buy:"
        );

        if (quantityInput == null) return;
/* 
        int quantity = Integer.parseInt(quantityInput);
        This code will replace to ignore non numeric characters
*/
int quantity;

try {

    quantity = Integer.parseInt(quantityInput);

    if (quantity <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Enter a valid quantity!"
        );

        return;
    }

}
catch (Exception e) {

    JOptionPane.showMessageDialog(
            this,
            "Invalid input!"
    );

    return;
}
/* 
        This code has been replaced to ignore non nimeric characters
        int quantity = Integer.parseInt(quantityInput);
*/
        Stock stock = market.getStock(symbol);

        boolean success = user.buyStock(stock, quantity);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Stock purchased successfully!");
        }
        else {
            JOptionPane.showMessageDialog(this,
                    "Insufficient balance!");
        }

        loadPortfolioData();
    }

     private void sellStock() {

        int selectedRow = portfolioTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a stock first!");
            return;
        }

        String symbol =
                portfolioModel.getValueAt(selectedRow, 0).toString();

        String quantityInput = JOptionPane.showInputDialog(
                this,
                "Enter quantity to sell:"
        );

        if (quantityInput == null) return;
        /*This code will ignore non numeric characters
        int quantity = Integer.parseInt(quantityInput);
        */
       int quantity;

try {

    quantity = Integer.parseInt(quantityInput);

    if (quantity <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Enter a valid quantity!"
        );

        return;
    }

}
catch (Exception e) {

    JOptionPane.showMessageDialog(
            this,
            "Invalid input!"
    );

    return;
}
       /* 
        int quantity = Integer.parseInt(quantityInput);
        This code has been repaced to ignoere the non numeric characters
        */
        Stock stock = market.getStock(symbol);

        boolean success = user.sellStock(stock, quantity);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Stock sold successfully!");
        }
        else {
            JOptionPane.showMessageDialog(this,
                    "Not enough shares!");
        }


        loadPortfolioData();
    }
}