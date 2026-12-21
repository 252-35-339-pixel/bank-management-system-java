package bankmanagement;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BankManagementSystem extends JFrame {
    private final List<BankAccount> accounts = new ArrayList<>();
    private final DefaultTableModel accountModel = new DefaultTableModel(
            new String[]{"Account Number", "Account Holder", "Account Type", "Balance (BDT)"}, 0) {
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final DefaultTableModel transactionModel = new DefaultTableModel(
            new String[]{"Date / Time", "Account Number", "Transaction", "Amount (BDT)"}, 0) {
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JLabel totalAccounts = new JLabel("0");
    private final JLabel totalBalance = new JLabel("BDT 0.00");
    private final JTextField accountNoField = new JTextField(16);
    private final JTextField holderField = new JTextField(16);
    private final JComboBox<String> typeField = new JComboBox<>(new String[]{"Savings", "Current"});
    private final JTextField openingField = new JTextField(16);
    private final JTextField operationAccountField = new JTextField(14);
    private final JTextField amountField = new JTextField(12);
    private final JLabel selectedBalance = new JLabel("Current balance: BDT 0.00");

    public BankManagementSystem(boolean demo) {
        super("Bank Management System | DIU OOP Lab Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(244, 247, 249));
        if (demo) loadDemoData();
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(), BorderLayout.CENTER);
        refreshTables();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(13, 83, 72));
        header.setBorder(new EmptyBorder(18, 24, 18, 24));
        JLabel title = new JLabel("BANK MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE); title.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel subtitle = new JLabel("Account services  /  Deposits  /  Withdrawals  /  Transaction records");
        subtitle.setForeground(new Color(218, 239, 234)); subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 5)); text.setOpaque(false);
        text.add(title); text.add(subtitle); header.add(text, BorderLayout.WEST);
        JLabel brand = new JLabel("SE217  |  OOP LAB"); brand.setForeground(Color.WHITE); brand.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.add(brand, BorderLayout.EAST); return header;
    }

    private JTabbedPane buildTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.addTab("Dashboard", dashboardPanel());
        tabs.addTab("Create Account", createPanel());
        tabs.addTab("Deposit / Withdraw", transactionPanel());
        tabs.addTab("Accounts", accountsPanel());
        tabs.addTab("Transaction History", historyPanel());
        return tabs;
    }

    private JPanel basePanel() { JPanel p = new JPanel(new BorderLayout(15, 15)); p.setBackground(new Color(244,247,249)); p.setBorder(new EmptyBorder(22,22,22,22)); return p; }
    private JPanel dashboardPanel() {
        JPanel p = basePanel();
        JLabel heading = new JLabel("Overview"); heading.setFont(new Font("SansSerif", Font.BOLD, 22)); p.add(heading, BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(1,2,18,18)); cards.setOpaque(false);
        cards.add(statCard("TOTAL ACCOUNTS", totalAccounts, new Color(22,112,97)));
        cards.add(statCard("TOTAL DEPOSITS", totalBalance, new Color(44,104,160)));
        p.add(cards, BorderLayout.CENTER);
        JTextArea note = new JTextArea("Welcome to Bank Management System.\nUse the tabs above to create accounts, deposit or withdraw money, view account balances, and review transaction history.");
        note.setEditable(false); note.setFont(new Font("SansSerif", Font.PLAIN, 15)); note.setBackground(Color.WHITE); note.setBorder(new EmptyBorder(18,18,18,18));
        p.add(note, BorderLayout.SOUTH); return p;
    }
    private JPanel statCard(String caption, JLabel value, Color color) {
        JPanel c = new JPanel(new GridLayout(2,1,5,5)); c.setBackground(Color.WHITE); c.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0,5,0,0,color), new EmptyBorder(22,22,22,22)));
        JLabel label = new JLabel(caption); label.setForeground(new Color(95,105,112)); label.setFont(new Font("SansSerif",Font.BOLD,13));
        value.setForeground(color); value.setFont(new Font("SansSerif",Font.BOLD,28)); c.add(label); c.add(value); return c;
    }
    private JPanel createPanel() {
        JPanel p = basePanel(); JLabel heading = new JLabel("Create New Bank Account"); heading.setFont(new Font("SansSerif",Font.BOLD,21)); p.add(heading,BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout()); form.setBackground(Color.WHITE); form.setBorder(new EmptyBorder(25,30,25,30));
        GridBagConstraints g = new GridBagConstraints(); g.insets = new Insets(10,10,10,10); g.fill=GridBagConstraints.HORIZONTAL;
        addFormRow(form,g,0,"Account Number",accountNoField); addFormRow(form,g,1,"Account Holder Name",holderField); addFormRow(form,g,2,"Account Type",typeField); addFormRow(form,g,3,"Initial Deposit (BDT)",openingField);
        JButton create = primaryButton("Create Account"); create.addActionListener(e -> createAccount());
        g.gridx=1; g.gridy=4; form.add(create,g); p.add(form,BorderLayout.CENTER); return p;
    }
    private void addFormRow(JPanel panel, GridBagConstraints g, int row, String label, Component field) {
        g.gridx=0; g.gridy=row; g.weightx=0; JLabel l=new JLabel(label); l.setFont(new Font("SansSerif",Font.BOLD,13)); panel.add(l,g);
        g.gridx=1; g.weightx=1; field.setFont(new Font("SansSerif",Font.PLAIN,14)); panel.add(field,g);
    }
    private JPanel transactionPanel() {
        JPanel p=basePanel(); JLabel heading=new JLabel("Deposit or Withdraw Money"); heading.setFont(new Font("SansSerif",Font.BOLD,21)); p.add(heading,BorderLayout.NORTH);
        JPanel form=new JPanel(new GridBagLayout()); form.setBackground(Color.WHITE); form.setBorder(new EmptyBorder(25,30,25,30));
        GridBagConstraints g=new GridBagConstraints(); g.insets=new Insets(10,10,10,10); g.fill=GridBagConstraints.HORIZONTAL;
        addFormRow(form,g,0,"Account Number",operationAccountField); addFormRow(form,g,1,"Amount (BDT)",amountField);
        selectedBalance.setFont(new Font("SansSerif",Font.BOLD,14)); g.gridx=1;g.gridy=2;form.add(selectedBalance,g);
        JPanel buttons=new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); buttons.setOpaque(false);
        JButton deposit=primaryButton("Deposit"); deposit.addActionListener(e -> operate(true));
        JButton withdraw=primaryButton("Withdraw"); withdraw.addActionListener(e -> operate(false)); buttons.add(deposit);buttons.add(withdraw);
        g.gridx=1;g.gridy=3;form.add(buttons,g); p.add(form,BorderLayout.CENTER); return p;
    }
    private JPanel accountsPanel() { JPanel p=basePanel(); JLabel h=new JLabel("All Bank Accounts");h.setFont(new Font("SansSerif",Font.BOLD,21));p.add(h,BorderLayout.NORTH); JTable table=new JTable(accountModel);styleTable(table);p.add(new JScrollPane(table),BorderLayout.CENTER);return p; }
    private JPanel historyPanel() { JPanel p=basePanel(); JLabel h=new JLabel("Transaction History");h.setFont(new Font("SansSerif",Font.BOLD,21));p.add(h,BorderLayout.NORTH); JTable table=new JTable(transactionModel);styleTable(table);p.add(new JScrollPane(table),BorderLayout.CENTER);return p; }
    private void styleTable(JTable table) { table.setRowHeight(30);table.setFont(new Font("SansSerif",Font.PLAIN,13));table.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,13));table.setFillsViewportHeight(true); }
    private JButton primaryButton(String text) { JButton b=new JButton(text);b.setBackground(new Color(13,83,72));b.setForeground(Color.WHITE);b.setFocusPainted(false);b.setFont(new Font("SansSerif",Font.BOLD,13));b.setBorder(new EmptyBorder(10,18,10,18));return b; }
    private void createAccount() {
        try { String no=accountNoField.getText().trim(), name=holderField.getText().trim(); double amount=Double.parseDouble(openingField.getText().trim());
            if(no.isEmpty()||name.isEmpty()) throw new IllegalArgumentException("Please fill in all required fields.");
            if(find(no)!=null) throw new IllegalArgumentException("Account number already exists."); if(amount<0)throw new IllegalArgumentException("Initial deposit cannot be negative.");
            BankAccount a=new BankAccount(no,name,(String)typeField.getSelectedItem(),amount);accounts.add(a);record(a,"Account opened",amount);refreshTables();JOptionPane.showMessageDialog(this,"Account created successfully.");
            accountNoField.setText("");holderField.setText("");openingField.setText("");
        } catch(NumberFormatException ex){showError("Enter a valid initial deposit amount.");} catch(IllegalArgumentException ex){showError(ex.getMessage());}
    }
    private void operate(boolean deposit) {
        try { BankAccount a=find(operationAccountField.getText().trim());if(a==null)throw new IllegalArgumentException("Account not found.");double amount=Double.parseDouble(amountField.getText().trim());if(amount<=0)throw new IllegalArgumentException("Amount must be greater than zero.");if(!deposit&&amount>a.balance)throw new IllegalArgumentException("Insufficient balance.");a.balance += deposit?amount:-amount;record(a,deposit?"Deposit":"Withdrawal",amount);refreshTables();selectedBalance.setText(String.format("Current balance: BDT %,.2f",a.balance));JOptionPane.showMessageDialog(this,(deposit?"Deposit":"Withdrawal")+" successful.");amountField.setText("");
        } catch(NumberFormatException ex){showError("Enter a valid amount.");}catch(IllegalArgumentException ex){showError(ex.getMessage());}
    }
    private BankAccount find(String no){for(BankAccount a:accounts)if(a.number.equalsIgnoreCase(no))return a;return null;}
    private void record(BankAccount a,String type,double amount){transactionModel.addRow(new Object[]{java.time.LocalDateTime.now().withNano(0).toString(),a.number,type,String.format("%,.2f",amount)});}
    private void refreshTables(){accountModel.setRowCount(0);double total=0;for(BankAccount a:accounts){accountModel.addRow(new Object[]{a.number,a.holder,a.type,String.format("%,.2f",a.balance)});total+=a.balance;}totalAccounts.setText(String.valueOf(accounts.size()));totalBalance.setText(String.format("BDT %,.2f",total));}
    private void showError(String message){JOptionPane.showMessageDialog(this,message,"Input Error",JOptionPane.ERROR_MESSAGE);}
    private void loadDemoData(){BankAccount a=new BankAccount("1001","Irfan Bin Kabir Iram","Savings",5000);accounts.add(a);record(a,"Account opened",5000);a.balance+=1500;record(a,"Deposit",1500);a.balance-=500;record(a,"Withdrawal",500);BankAccount b=new BankAccount("1002","Nusrat Jahan","Current",12000);accounts.add(b);record(b,"Account opened",12000);}
    public static void main(String[] args){boolean demo=args.length>0&&args[0].equalsIgnoreCase("demo");SwingUtilities.invokeLater(()->new BankManagementSystem(demo).setVisible(true));}
    private static class BankAccount { final String number,holder,type; double balance; BankAccount(String n,String h,String t,double b){number=n;holder=h;type=t;balance=b;} }
}
