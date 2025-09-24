package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VibrantCalculator extends JFrame implements ActionListener {
    private JTextField display;
    private StringBuilder currentInput = new StringBuilder();
    private double result = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    private final Color bgColor = new Color(58, 12, 163);
    private final Color btnColor = new Color(255, 94, 0);
    private final Color btnTextColor = new Color(255, 255, 255);
    private final Color accentColor = new Color(255, 0, 110);

    public VibrantCalculator() {
        setTitle("Vibrant Web Calculator");
        setSize(350, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgColor);

        display = new JTextField("0");
        display.setFont(new Font("Consolas", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(accentColor);
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(bgColor);
        String[] buttons = {
            "C", "+/-", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", "^"
        };
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial Black", Font.BOLD, 22));
            btn.setBackground(btnColor);
            btn.setForeground(btnTextColor);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(accentColor, 2));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.matches("[0-9]")) {
            if (startNewNumber) {
                currentInput.setLength(0);
                startNewNumber = false;
            }
            currentInput.append(cmd);
            display.setText(currentInput.toString());
        } else if (cmd.equals(".")) {
            if (startNewNumber) {
                currentInput.setLength(0);
                currentInput.append("0");
                startNewNumber = false;
            }
            if (!currentInput.toString().contains(".")) {
                currentInput.append(".");
                display.setText(currentInput.toString());
            }
        } else if (cmd.equals("C")) {
            currentInput.setLength(0);
            display.setText("0");
            result = 0;
            operator = "";
            startNewNumber = true;
        } else if (cmd.equals("+/-")) {
            if (currentInput.length() > 0) {
                if (currentInput.charAt(0) == '-') {
                    currentInput.deleteCharAt(0);
                } else {
                    currentInput.insert(0, '-');
                }
                display.setText(currentInput.toString());
            }
        } else if (cmd.equals("%")) {
            if (currentInput.length() > 0) {
                double val = Double.parseDouble(currentInput.toString()) / 100.0;
                currentInput = new StringBuilder(Double.toString(val));
                display.setText(currentInput.toString());
            }
        } else if (cmd.equals("^")) {
            processOperator("^");
        } else if (cmd.equals("/")) {
            processOperator("/");
        } else if (cmd.equals("*")) {
            processOperator("*");
        } else if (cmd.equals("-")) {
            processOperator("-");
        } else if (cmd.equals("+")) {
            processOperator("+");
        } else if (cmd.equals("=")) {
            calculate();
            operator = "";
        }
    }

    private void processOperator(String op) {
        if (!operator.isEmpty()) {
            calculate();
        } else if (currentInput.length() > 0) {
            result = Double.parseDouble(currentInput.toString());
        }
        operator = op;
        startNewNumber = true;
    }

    private void calculate() {
        if (operator.isEmpty() || currentInput.length() == 0) return;
        double operand = Double.parseDouble(currentInput.toString());
        switch (operator) {
            case "+": result += operand; break;
            case "-": result -= operand; break;
            case "*": result *= operand; break;
            case "/": result = operand == 0 ? 0 : result / operand; break;
            case "^": result = Math.pow(result, operand); break;
        }
        display.setText(String.valueOf(result));
        currentInput = new StringBuilder(String.valueOf(result));
        startNewNumber = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VibrantCalculator calc = new VibrantCalculator();
            calc.setVisible(true);
        });
    }
}
