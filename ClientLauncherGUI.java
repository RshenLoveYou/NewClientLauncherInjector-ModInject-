import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ClientLauncherGUI extends JFrame {
    //创建要使用的JFrame变量
    public JLabel label;
    public JButton jSubmit;
    public JTextField input;
    public JPanel panel;
    public JButton chooseButton;
    public ClientLauncherGUI() {
        setSize(300, 150);
        //设置默认关闭操作
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置标题
        setTitle("小智CL注入Mod版");
        label = new JLabel("请选择或者你要注入的路径");
        input = new JTextField(20);
        chooseButton = new JButton("选择文件");
        jSubmit = new JButton("确定");
        panel = new JPanel();
        //对选择文件添加按钮监听
        chooseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                //定义一个返回值变量 看是否点击了打开按钮
                int returnVal = fileChooser.showOpenDialog(null);
                //对这个返回值进行判断 如果==1 则在输入框输出该文本
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    input.setText(fileChooser.getSelectedFile().getAbsolutePath());
                }
            }
        });
        jSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String targetDirPath = input.getText().trim();
                if (targetDirPath.isEmpty()){
                    JOptionPane.showMessageDialog(ClientLauncherGUI.this,"请输入文件路径或者选择文件路径");
                    return;
                }
                File sourceFile = new File("./resources/XiaoZhiClientLauncher.jar");
                if (!sourceFile.exists()){
                    JOptionPane.showMessageDialog(ClientLauncherGUI.this,"CL文件资源缺失");
                    return;
                }
                File targetDir = new File(targetDirPath);
                try {
                    Path sourcePath = sourceFile.toPath();
                    Path targetPath = Paths.get(targetDirPath, sourceFile.getName());
                    //复制文件
                    Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
                    JOptionPane.showMessageDialog(ClientLauncherGUI.this,"注入成功！");
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(ClientLauncherGUI.this,"注入失败!"+ex.getMessage());
                }
            }
        });
        //将组件添加到面板
        panel.add(label);
        panel.add(input);
        panel.add(chooseButton);
        panel.add(jSubmit);
        //将面板添加到窗口
        add(panel);
        setVisible(true);
        setLocationRelativeTo(null);
        panel.setLayout(new FlowLayout());
    }
}
