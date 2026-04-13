import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMSimulator extends JFrame implements ActionListener {

    JLabel title, balanceLabel;
    JTextField amountField;
    JButton depositBtn, withdrawBtn, checkBtn;

    double balance = 1000;

    public ATMSimulator() {

        // Frame settings
        setTitle("ATM Machine");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(30, 30, 30));

        // Title
        title = new JLabel("ATM MACHINE");
        title.setBounds(130, 20, 200, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        // Amount field
        amountField = new JTextField();
        amountField.setBounds(80, 70, 220, 30);
        add(amountField);

        // Buttons
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        checkBtn = new JButton("Check Balance");

        depositBtn.setBounds(50, 120, 100, 30);
        withdrawBtn.setBounds(160, 120, 100, 30);
        checkBtn.setBounds(110, 170, 150, 30);

        add(depositBtn);
        add(withdrawBtn);
        add(checkBtn);

        // Balance label
        balanceLabel = new JLabel("Balance: " + balance);
        balanceLabel.setBounds(130, 220, 200, 30);
        balanceLabel.setForeground(Color.GREEN);
        add(balanceLabel);

        // Action listeners
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        checkBtn.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        String text = amountField.getText();
        double amt = 0;

        if (!text.isEmpty()) {
            amt = Double.parseDouble(text);
        }

        if (e.getSource() == depositBtn) {
            if (amt > 0) {
                balance += amt;
                JOptionPane.showMessageDialog(this, "Deposited: " + amt);
            }
        }

        if (e.getSource() == withdrawBtn) {
            if (amt > balance) {
                JOptionPane.showMessageDialog(this, "Insufficient Balance!");
            } else {
                balance -= amt;
                JOptionPane.showMessageDialog(this, "Withdrawn: " + amt);
            }
        }

        if (e.getSource() == checkBtn) {
            JOptionPane.showMessageDialog(this, "Current Balance: " + balance);
        }

        balanceLabel.setText("Balance: " + balance);
        amountField.setText("");
    }

    public static void main(String[] args) {
        new ATMSimulator().setVisible(true);
    }
                               }
