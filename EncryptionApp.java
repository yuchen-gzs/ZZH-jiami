import javax.swing.*;
import javax.swing.UIManager;

/**
 * 加密程序主入口类
 * 屿宸网络科技工作室·加密系统 v1.0
 * 
 * 功能特性：
 * - 支持多种加密算法：AES、DES、Base64、MD5、SHA-256、凯撒密码
 * - 友好的图形用户界面
 * - 支持加密和解密操作
 * - 随机密钥生成功能
 * - 结果复制到剪贴板
 * 
 * 使用方法：
 * 1. 在输入框中输入要处理的文本
 * 2. 选择加密算法和操作类型
 * 3. 输入密码（如果需要）
 * 4. 点击"执行操作"按钮
 * 5. 在输出框中查看结果
 */
public class EncryptionApp {
    
    public static void main(String[] args) {
        // 设置系统外观
        try {
            // 使用系统默认外观
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // 使用默认外观
            System.err.println("使用默认外观");
        }
        
        // 在事件调度线程中创建和显示GUI
        SwingUtilities.invokeLater(() -> {
            try {
                // 创建并显示主窗口
                EncryptionGUI gui = new EncryptionGUI();
                gui.setVisible(true);
                
                // 显示欢迎信息
                showWelcomeMessage();
                
            } catch (Exception e) {
                System.err.println("启动程序时发生错误: " + e.getMessage());
                e.printStackTrace();
                
                // 显示错误对话框
                JOptionPane.showMessageDialog(null, 
                    "程序启动失败: " + e.getMessage(), 
                    "错误", 
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
    
    /**
     * 显示欢迎信息
     */
    private static void showWelcomeMessage() {
        String welcomeMessage = 
            "欢迎使用屿宸网络科技工作室·加密系统！\n\n" +
            "支持的加密算法：\n" +
            "• AES - 高级加密标准（推荐）\n" +
            "• DES - 数据加密标准\n" +
            "• Base64 - 编码/解码\n" +
            "• MD5 - 消息摘要算法\n" +
            "• SHA-256 - 安全哈希算法\n" +
            "• 凯撒密码 - 经典替换密码\n\n" +
            "使用提示：\n" +
            "1. 选择合适的加密算法\n" +
            "2. 输入要处理的文本\n" +
            "3. 设置密码（如果需要）\n" +
            "4. 执行加密或解密操作\n\n" +
            "注意：请妥善保管您的密码！";
        
        // 延迟显示欢迎信息，避免与主窗口显示冲突
        Timer timer = new Timer(500, e -> {
            JOptionPane.showMessageDialog(null, 
                welcomeMessage, 
                "屿宸网络科技工作室·加密系统 v1.0", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    /**
     * 获取程序版本信息
     */
    public static String getVersionInfo() {
        return "屿宸网络科技工作室·加密系统 v1.0\n" +
               "支持多种加密算法的图形化工具\n" +
               "开发语言：Java\n" +
               "界面框架：Swing\n" +
               "开发者：屿宸网络科技工作室";
    }
    
    /**
     * 获取支持的算法列表
     */
    public static String[] getSupportedAlgorithms() {
        return new String[]{"AES", "DES", "Base64", "MD5", "SHA-256", "凯撒密码"};
    }
}