import javax.swing.*;
import java.awt.event.*;

public class Exam extends JFrame implements ActionListener {

    JLabel question;
    JRadioButton a,b,c,d;
    ButtonGroup bg;
    JButton next;

    int score = 0;
    int q = 0;

    String[][] questions = {
        {"What is JVM?", "Java Virtual Machine", "Java Variable Method", "Joint VM", "None"},
        {"Which language is platform independent?", "C", "C++", "Java", "Python"}
    };

    int[] answers = {0,2};

    public Exam() {
        setTitle("Online Examination");
        setSize(500,300);
        setLayout(null);

        question = new JLabel();
        question.setBounds(20,20,450,30);
        add(question);

        a = new JRadioButton();
        b = new JRadioButton();
        c = new JRadioButton();
        d = new JRadioButton();

        a.setBounds(20,60,200,30);
        b.setBounds(20,90,200,30);
        c.setBounds(20,120,200,30);
        d.setBounds(20,150,200,30);

        add(a); add(b); add(c); add(d);

        bg = new ButtonGroup();
        bg.add(a); bg.add(b); bg.add(c); bg.add(d);

        next = new JButton("Next");
        next.setBounds(200,200,100,30);
        next.addActionListener(this);
        add(next);

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        question.setText(questions[q][0]);
        a.setText(questions[q][1]);
        b.setText(questions[q][2]);
        c.setText(questions[q][3]);
        d.setText(questions[q][4]);
        bg.clearSelection();
    }

    public void actionPerformed(ActionEvent e) {
        int selected = -1;
        if(a.isSelected()) selected = 0;
        if(b.isSelected()) selected = 1;
        if(c.isSelected()) selected = 2;
        if(d.isSelected()) selected = 3;

        if(selected == answers[q]) score++;

        q++;
        if(q < questions.length) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(this, "Your Score: " + score);
            System.exit(0);
        }
    }
}