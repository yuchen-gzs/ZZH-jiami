import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.UIManager;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 屿宸网络科技工作室·加密系统图形用户界面
 * 提供友好的加密解密操作界面
 */
public class EncryptionGUI extends JFrame {
    
    // 界面组件
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JTextField passwordField;
    private JComboBox<String> algorithmComboBox;
    private JComboBox<String> operationComboBox;
    private JTextField caesarShiftField;
    private JButton processButton;
    private JButton clearButton;
    private JButton copyButton;
    private JButton generateKeyButton;
    
    // 算法选项
    private final String[] algorithms = {"AES", "DES", "Base64", "MD5", "SHA-256", "凯撒密码"};
    private final String[] operations = {"加密", "解密"};
    
    public EncryptionGUI() {
        initializeGUI();
    }
    
    /**
     * 初始化图形用户界面
     */
    private void initializeGUI() {
        setTitle("屿宸网络科技工作室·加密系统 v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // 创建主面板
        createMainPanel();
        
        // 创建控制面板
        createControlPanel();
        
        // 创建按钮面板
        createButtonPanel();
        
        // 设置窗口属性
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // 设置外观
        try {
            // 使用默认外观，确保兼容性
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            // 使用默认外观
        }
    }
    
    /**
     * 创建主面板（输入输出文本区域）
     */
    private void createMainPanel() {
        JPanel mainPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        
        // 输入文本区域
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(new TitledBorder("输入文本"));
        
        inputTextArea = new JTextArea(8, 50);
        inputTextArea.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JScrollPane inputScrollPane = new JScrollPane(inputTextArea);
        inputScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        inputPanel.add(inputScrollPane, BorderLayout.CENTER);
        
        // 输出文本区域
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(new TitledBorder("输出结果"));
        
        outputTextArea = new JTextArea(8, 50);
        outputTextArea.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        outputTextArea.setLineWrap(true);
        outputTextArea.setWrapStyleWord(true);
        outputTextArea.setEditable(false);
        outputTextArea.setBackground(new Color(248, 248, 248));
        outputTextArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JScrollPane outputScrollPane = new JScrollPane(outputTextArea);
        outputScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        outputPanel.add(outputScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(inputPanel);
        mainPanel.add(outputPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    /**
     * 创建控制面板（算法选择、密码输入等）
     */
    private void createControlPanel() {
        JPanel controlPanel = new JPanel(new GridBagLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("加密设置"));
        controlPanel.setPreferredSize(new Dimension(0, 120));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // 算法选择
        gbc.gridx = 0; gbc.gridy = 0;
        controlPanel.add(new JLabel("加密算法:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        algorithmComboBox = new JComboBox<>(algorithms);
        algorithmComboBox.setPreferredSize(new Dimension(120, 25));
        algorithmComboBox.addActionListener(e -> updateUIForAlgorithm());
        controlPanel.add(algorithmComboBox, gbc);
        
        // 操作类型
        gbc.gridx = 2; gbc.gridy = 0;
        controlPanel.add(new JLabel("操作类型:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 0;
        operationComboBox = new JComboBox<>(operations);
        operationComboBox.setPreferredSize(new Dimension(80, 25));
        controlPanel.add(operationComboBox, gbc);
        
        // 密码输入
        gbc.gridx = 0; gbc.gridy = 1;
        controlPanel.add(new JLabel("密码:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.gridwidth = 2;
        passwordField = new JTextField(20);
        passwordField.setPreferredSize(new Dimension(200, 25));
        controlPanel.add(passwordField, gbc);
        
        // 生成密钥按钮
        gbc.gridx = 3; gbc.gridy = 1;
        gbc.gridwidth = 1;
        generateKeyButton = new JButton("生成密钥");
        generateKeyButton.setPreferredSize(new Dimension(80, 25));
        generateKeyButton.addActionListener(this::generateRandomKey);
        controlPanel.add(generateKeyButton, gbc);
        
        // 凯撒密码偏移量
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel caesarLabel = new JLabel("偏移量:");
        controlPanel.add(caesarLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        caesarShiftField = new JTextField("3", 10);
        caesarShiftField.setPreferredSize(new Dimension(100, 25));
        caesarShiftField.setVisible(false);
        caesarLabel.setVisible(false);
        controlPanel.add(caesarShiftField, gbc);
        
        add(controlPanel, BorderLayout.NORTH);
        
        // 初始化UI状态
        updateUIForAlgorithm();
    }
    
    /**
     * 创建按钮面板
     */
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        
        // 处理按钮
        processButton = new JButton("执行操作");
        processButton.setPreferredSize(new Dimension(100, 30));
        processButton.setBackground(new Color(70, 130, 180));
        processButton.setForeground(Color.WHITE);
        processButton.setFocusPainted(false);
        processButton.addActionListener(this::processText);
        
        // 清空按钮
        clearButton = new JButton("清空");
        clearButton.setPreferredSize(new Dimension(80, 30));
        clearButton.addActionListener(this::clearText);
        
        // 复制按钮
        copyButton = new JButton("复制结果");
        copyButton.setPreferredSize(new Dimension(100, 30));
        copyButton.addActionListener(this::copyResult);
        
        buttonPanel.add(processButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(copyButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * 根据选择的算法更新UI
     */
    private void updateUIForAlgorithm() {
        String selectedAlgorithm = (String) algorithmComboBox.getSelectedItem();
        
        // 根据算法类型显示/隐藏相关控件
        boolean needPassword = !"Base64".equals(selectedAlgorithm) && 
                              !"MD5".equals(selectedAlgorithm) && 
                              !"SHA-256".equals(selectedAlgorithm);
        
        boolean isCaesar = "凯撒密码".equals(selectedAlgorithm);
        boolean isHash = "MD5".equals(selectedAlgorithm) || "SHA-256".equals(selectedAlgorithm);
        
        passwordField.setEnabled(needPassword && !isCaesar);
        generateKeyButton.setEnabled("AES".equals(selectedAlgorithm) || "DES".equals(selectedAlgorithm));
        
        // 凯撒密码显示偏移量输入
        Component[] components = ((JPanel) getContentPane().getComponent(0)).getComponents();
        for (Component comp : components) {
            if (comp instanceof JLabel && ((JLabel) comp).getText().equals("偏移量:")) {
                comp.setVisible(isCaesar);
            }
        }
        caesarShiftField.setVisible(isCaesar);
        
        // 哈希算法只能加密
        if (isHash) {
            operationComboBox.setSelectedItem("加密");
            operationComboBox.setEnabled(false);
        } else {
            operationComboBox.setEnabled(true);
        }
        
        repaint();
    }
    
    /**
     * 处理文本（加密/解密）
     */
    private void processText(ActionEvent e) {
        try {
            String inputText = inputTextArea.getText().trim();
            if (inputText.isEmpty()) {
                showMessage("请输入要处理的文本！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String algorithm = (String) algorithmComboBox.getSelectedItem();
            String operation = (String) operationComboBox.getSelectedItem();
            String password = passwordField.getText();
            String result = "";
            
            // 根据算法和操作类型处理文本
            switch (algorithm) {
                case "AES":
                    if (password.isEmpty()) {
                        showMessage("AES加密需要密码！", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if ("加密".equals(operation)) {
                        result = EncryptionManager.encryptAES(inputText, password);
                    } else {
                        result = EncryptionManager.decryptAES(inputText, password);
                    }
                    break;
                    
                case "DES":
                    if (password.isEmpty()) {
                        showMessage("DES加密需要密码！", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if ("加密".equals(operation)) {
                        result = EncryptionManager.encryptDES(inputText, password);
                    } else {
                        result = EncryptionManager.decryptDES(inputText, password);
                    }
                    break;
                    
                case "Base64":
                    if ("加密".equals(operation)) {
                        result = EncryptionManager.encodeBase64(inputText);
                    } else {
                        result = EncryptionManager.decodeBase64(inputText);
                    }
                    break;
                    
                case "MD5":
                    result = EncryptionManager.hashMD5(inputText);
                    break;
                    
                case "SHA-256":
                    result = EncryptionManager.hashSHA256(inputText);
                    break;
                    
                case "凯撒密码":
                    try {
                        int shift = Integer.parseInt(caesarShiftField.getText());
                        if ("加密".equals(operation)) {
                            result = EncryptionManager.caesarEncrypt(inputText, shift);
                        } else {
                            result = EncryptionManager.caesarDecrypt(inputText, shift);
                        }
                    } catch (NumberFormatException ex) {
                        showMessage("偏移量必须是数字！", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    break;
            }
            
            outputTextArea.setText(result);
            
        } catch (Exception ex) {
            showMessage("操作失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * 清空文本
     */
    private void clearText(ActionEvent e) {
        inputTextArea.setText("");
        outputTextArea.setText("");
        passwordField.setText("");
    }
    
    /**
     * 复制结果到剪贴板
     */
    private void copyResult(ActionEvent e) {
        String result = outputTextArea.getText();
        if (!result.isEmpty()) {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                   .setContents(new java.awt.datatransfer.StringSelection(result), null);
            showMessage("结果已复制到剪贴板！", "提示", JOptionPane.INFORMATION_MESSAGE);
        } else {
            showMessage("没有可复制的内容！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * 生成随机密钥
     */
    private void generateRandomKey(ActionEvent e) {
        try {
            String algorithm = (String) algorithmComboBox.getSelectedItem();
            if ("AES".equals(algorithm) || "DES".equals(algorithm)) {
                String randomKey = EncryptionManager.generateRandomKey(algorithm);
                passwordField.setText(randomKey);
                showMessage("随机密钥已生成！", "提示", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            showMessage("生成密钥失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * 显示消息对话框
     */
    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
}