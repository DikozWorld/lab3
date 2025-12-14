import java.awt.*;
import java.awt.event.*;

// Кастомная кнопка, наследующая Button и обрабатывающая события мыши
class ColorButton extends Button implements MouseListener {
    private int singleClicks = 0;
    private int doubleClicks = 0;

    public ColorButton(String label) {
        super(label);
        this.setBackground(Color.LIGHT_GRAY);
        // Делаем саму кнопку слушателем событий мыши
        addMouseListener(this);
        updateText();
    }

    private void updateText() {
        // В AWT у Button метод называется setLabel, а не setText!
        setLabel("Однократных: " + singleClicks + ", Двойных: " + doubleClicks);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
            // Двойной клик
            doubleClicks++;
            // При двойном клике сначала приходит событие одинарного клика,
            // поэтому уменьшаем счетчик одинарных
            singleClicks--;
        } else if (e.getClickCount() == 1) {
            // Одинарный клик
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

    // Остальные методы интерфейса MouseListener (не используем, но должны быть)
    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}
}

// Главный класс программы
public class ButtonLab extends Frame {
    private Label statusLabel;
    private ColorButton colorButton;

    public ButtonLab() {
        setTitle("Лабораторная работа №3");
        setSize(500, 400);

        // Используем BorderLayout как наиболее подходящий
        setLayout(new BorderLayout(10, 10));

        // Создаем панель для радиокнопок
        Panel radioPanel = new Panel();
        radioPanel.setLayout(new GridLayout(1, 3, 10, 0));

        // Создаем группу радиокнопок
        CheckboxGroup radioGroup = new CheckboxGroup();

        // Создаем радиокнопки
        Checkbox radio1 = new Checkbox("Опция 1", radioGroup, false);
        Checkbox radio2 = new Checkbox("Опция 2", radioGroup, false);
        Checkbox radio3 = new Checkbox("Опция 3", radioGroup, false);

        // Добавляем обработчики событий для радиокнопок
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

        // Добавляем радиокнопки на панель
        radioPanel.add(radio1);
        radioPanel.add(radio2);
        radioPanel.add(radio3);

        // Создаем кастомную кнопку
        colorButton = new ColorButton("Кнопка");
        colorButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Создаем метку для отображения статуса
        statusLabel = new Label("Выберите опцию", Label.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setBackground(new Color(240, 240, 240));

        // Добавляем компоненты в окно
        add(radioPanel, BorderLayout.NORTH);
        add(colorButton, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        // Обработчик закрытия окна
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