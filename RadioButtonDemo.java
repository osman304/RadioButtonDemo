import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel pic;
    ButtonGroup group;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // creating radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // grouping buttons
        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // adding them to frame
        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        // image label
        pic = new JLabel();
        add(pic);

        // adding listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String pet = "";
        String img = "";

        if(bird.isSelected()){
            pet = "Bird";
            img = "images/bird.png";
        }
        else if(cat.isSelected()){
            pet = "Cat";
            img = "images/cat.png";
        }
        else if(dog.isSelected()){
            pet = "Dog";
            img = "images/dog.png";
        }
        else if(rabbit.isSelected()){
            pet = "Rabbit";
            img = "images/rabbit.png";
        }
        else if(pig.isSelected()){
            pet = "Pig";
            img = "images/pig.png";
        }

        // display image
        pic.setIcon(new ImageIcon(img));

        // show message
        JOptionPane.showMessageDialog(this, "You selected: " + pet);
    }

    public static void main(String args[]){
        new RadioButtonDemo();
    }
}