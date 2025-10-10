import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;


/*
/ Adapted from ControlDemo sample code by Tom Wulf
/ @author Matt Bennett
*/

public class PizzaGUIFrame extends JFrame
{
    JPanel mainPnl;
    JPanel crustAndSizePnl;
    JPanel radioPnl;
    JPanel checkPnl;
    JPanel comboPnl;
    JPanel orderPnl;
    JPanel controlPnl;

    JRadioButton thinRB;
    JRadioButton regularRB;
    JRadioButton deepDishRB;

    JComboBox sizeCB;

    JCheckBox cottonCandyCB;
    JCheckBox candyCornCB;
    JCheckBox oreosCB;
    JCheckBox goobersCB;
    JCheckBox raisinetsCB;
    JCheckBox funDipCB;

    JTextArea orderArea;
    JScrollPane scroller;

    JButton orderBtn;
    JButton clearBtn;
    JButton quitBtn;
    
    String order="";

    public PizzaGUIFrame()
    {
        mainPnl = new JPanel();
        mainPnl.setLayout(new FlowLayout());

        crustAndSizePnl = new JPanel();
        crustAndSizePnl.setLayout(new GridLayout(1,2));
        crustAndSizePnl.setPreferredSize(new Dimension(450, 150));

        createRadioPanel();
        crustAndSizePnl.add(radioPnl);
        radioPnl.setBackground(Color.PINK);

        createComboPanel();
        crustAndSizePnl.add(comboPnl);
        comboPnl.setBackground(Color.PINK);

        mainPnl.add(crustAndSizePnl);

        createCheckPanel();
        mainPnl.add(checkPnl);
        checkPnl.setBackground(Color.CYAN);
        checkPnl.setPreferredSize(new Dimension(450, 100));

        createOrderPanel();
        mainPnl.add(orderPnl);
        orderPnl.setBackground(Color.ORANGE);
        orderPnl.setPreferredSize(new Dimension(450, 250));

        createControlPanel();
        mainPnl.add(controlPnl);
        controlPnl.setBackground(Color.GREEN);
        controlPnl.setPreferredSize(new Dimension(450, 80));

        add(mainPnl);
        setTitle("Order Your Candy Pizza Here!");
        setSize(480, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createRadioPanel()
    {
        radioPnl = new JPanel();
        radioPnl.setLayout(new GridLayout(3, 1));
        radioPnl.setBorder(new TitledBorder(new EtchedBorder(),"Candy Pizza Crust"));

        thinRB  = new JRadioButton("Thin");
        thinRB.setFont(new Font("Verdana", Font.PLAIN, 14));
        regularRB = new JRadioButton("Regular");
        regularRB.setFont(new Font("Verdana", Font.PLAIN, 14));
        deepDishRB  = new JRadioButton("Deep-dish");
        deepDishRB.setFont(new Font("Verdana", Font.PLAIN, 14));

        radioPnl.add(thinRB);
        radioPnl.add(regularRB);
        radioPnl.add(deepDishRB);

        regularRB.setSelected(true);

        ButtonGroup group = new ButtonGroup();
        group.add(thinRB);
        group.add(regularRB);
        group.add(deepDishRB);
    }

    private void createComboPanel()
    {
       comboPnl = new JPanel();
       comboPnl.setBorder(new TitledBorder(new EtchedBorder(),"Candy Pizza Size"));

        sizeCB = new JComboBox();
        sizeCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        sizeCB.addItem("Small");
        sizeCB.addItem("Medium");
        sizeCB.addItem("Large");
        sizeCB.addItem("Super");
        comboPnl.add(sizeCB);
    }

    private void createCheckPanel()
    {
        checkPnl = new JPanel();
        checkPnl.setLayout(new GridLayout(2,4));
        checkPnl.setBorder(new TitledBorder(new EtchedBorder(),"Candy Pizza Toppings"));

        cottonCandyCB = new JCheckBox("Cotton Candy");
        cottonCandyCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        candyCornCB = new JCheckBox("Candy Corn");
        candyCornCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        oreosCB = new JCheckBox("Oreos");
        oreosCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        goobersCB = new JCheckBox("Goobers");
        goobersCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        raisinetsCB = new JCheckBox("Raisinets");
        raisinetsCB.setFont(new Font("Verdana", Font.PLAIN, 14));
        funDipCB = new JCheckBox("Fun Dip");
        funDipCB.setFont(new Font("Verdana", Font.PLAIN, 14));

        checkPnl.add(cottonCandyCB);
        checkPnl.add(candyCornCB);
        checkPnl.add(oreosCB);
        checkPnl.add(goobersCB);
        checkPnl.add(raisinetsCB);
        checkPnl.add(funDipCB);
    }

    private void createOrderPanel() {
        orderPnl = new JPanel();
        orderPnl.setBorder(new TitledBorder(new EtchedBorder(), "Your Order"));

        orderArea = new JTextArea(11, 30);
        orderArea.setFont(new Font("Verdana", Font.PLAIN, 14));
        orderArea.setEditable(false);

        scroller = new JScrollPane(orderArea);
        orderPnl.add(scroller);
    }

        private void createControlPanel()
    {
        controlPnl = new JPanel();
        controlPnl.setBorder(new TitledBorder(new EtchedBorder(),"Controls"));

        orderBtn = new JButton("Place Order");
        orderBtn.addActionListener(
                (ActionEvent ae) ->
                {
                    // Generate a result string and then display it with a Message Dialog
                    order ="Your Order Details:\n";
                    // get the crust type
                    order += "Candy Pizza Crust Type: ";
                    if(thinRB.isSelected())
                        order += "Thin\n";
                    else if(regularRB.isSelected())
                        order += "Regular\n";
                    else if(deepDishRB.isSelected())
                        order += "Deep-dish\n";

                    // get the size
                    order += "Candy Pizza Size: ";
                    order += (String) sizeCB.getSelectedItem();
                    order += "\n";
                    
                    // get the toppings
                    order += "With these Candy Toppings:\n";
                    if (cottonCandyCB.isSelected())
                        order += "\tCotton Candy\n";

                    if (candyCornCB.isSelected())
                        order += "\tCandy Corn\n";

                    if (oreosCB.isSelected())
                        order += "\tOreos\n";

                    if (goobersCB.isSelected())
                        order += "\tGoobers\n";

                    if (raisinetsCB.isSelected())
                        order += "\tRaisinets\n";

                    if (funDipCB.isSelected())
                        order += "\tFun Dip\n";
                    
                    orderArea.setText(order);
                }
        );

        clearBtn = new JButton("Clear Order");
        clearBtn.addActionListener(
                (ActionEvent ae) ->
                {
                    regularRB.setSelected(true);
                    sizeCB.setSelectedItem("Small");
                    cottonCandyCB.setSelected(false);
                    candyCornCB.setSelected(false);
                    oreosCB.setSelected(false);
                    goobersCB.setSelected(false);
                    raisinetsCB.setSelected(false);
                    funDipCB.setSelected(false);
                    orderArea.setText("");
                }
        );

        quitBtn = new JButton("Quit!");
        quitBtn.addActionListener((ActionEvent ae) -> System.exit(0));

        controlPnl.add(orderBtn);
        controlPnl.add(clearBtn);
        controlPnl.add(quitBtn);
    }
}
