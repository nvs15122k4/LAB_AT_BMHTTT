package week_05;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/** Hàm dựng điều khiển Null Layout dùng chung cho các form (thay cho mã do NetBeans GUI Builder sinh). */
final class UiKit {

    private UiKit() {
    }

    static void frame(JFrame f, String title, int w, int h, boolean dispose) {
        f.setTitle(title);
        f.setDefaultCloseOperation(dispose ? JFrame.DISPOSE_ON_CLOSE : JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);
        f.getContentPane().setPreferredSize(new java.awt.Dimension(w, h));
        f.pack();
        f.setResizable(false);
    }

    static JLabel label(JFrame f, String text, int x, int y, int w, int h) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, w, h);
        f.add(l);
        return l;
    }

    static JLabel title(JFrame f, String text, int x, int y, int w) {
        JLabel l = label(f, text, x, y, w, 34);
        l.setFont(new Font("Segoe UI", Font.BOLD, 18));
        return l;
    }

    static JTextField field(JFrame f, String text, int x, int y, int w, boolean editable) {
        JTextField t = new JTextField(text);
        t.setBounds(x, y, w, 28);
        t.setEditable(editable);
        f.add(t);
        return t;
    }

    static JTextArea area(JFrame f, int x, int y, int w, int h, boolean wrap, boolean editable) {
        JTextArea a = new JTextArea();
        a.setLineWrap(wrap);
        a.setEditable(editable);
        JScrollPane sp = new JScrollPane(a);
        sp.setBounds(x, y, w, h);
        f.add(sp);
        return a;
    }

    static JButton button(JFrame f, String text, int x, int y, int w) {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, 30);
        f.add(b);
        return b;
    }
}
