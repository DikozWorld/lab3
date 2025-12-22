import java.awt.*;
import java.awt.event.*;

class ColorButton extends Button implements MouseListener {
    private int singleClicks = 0;
    private int doubleClicks = 0;

    public ColorButton(String label) {
        super(label);
        this.setBackground(Color.LIGHT_GRAY);
        addMouseListener(this);
        updateText();
    }

    private void updateText() {
        setLabel("Однократных: " + singleClicks + ", Двойных: " + doubleClicks);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
            doubleClicks++;
            singleClicks--;
        } else if (e.getClickCount() == 1) {
            singleClicks++;
        }
        updateText();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        setBackground(new Color(250, 128, 114));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        setBackground(Color.LIGHT_GRAY);
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}
}

public class ButtonLab extends Frame {
    private Label statusLabel;
    private ColorButton colorButton;

    public ButtonLab() {
        setTitle("Лабораторная работа N3");
        setSize(500, 400);

        setLayout(new BorderLayout(10, 10));

        Panel radioPanel = new Panel();
        radioPanel.setLayout(new GridLayout(1, 3, 10, 0));

        CheckboxGroup radioGroup = new CheckboxGroup();

        Checkbox radio1 = new Checkbox("Опция 1", radioGroup, false);
        Checkbox radio2 = new Checkbox("Опция 2", radioGroup, false);
        Checkbox radio3 = new Checkbox("Опция 3", radioGroup, false);

        ItemListener radioListener = new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                Checkbox selected = (Checkbox)e.getSource();
                statusLabel.setText("Выбрано: " + selected.getLabel());
            }
        };

        radio1.addItemListener(radioListener);
        radio2.addItemListener(radioListener);
        radio3.addItemListener(radioListener);

        radioPanel.add(radio1);
        radioPanel.add(radio2);
        radioPanel.add(radio3);

        colorButton = new ColorButton("Кнопка");
        colorButton.setFont(new Font("Arial", Font.BOLD, 14));

        statusLabel = new Label("Выберите опцию", Label.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setBackground(new Color(240, 240, 240));

        add(radioPanel, BorderLayout.NORTH);
        add(colorButton, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        ButtonLab app = new ButtonLab();
        app.setVisible(true);
    }
}
