package Assignment;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.ArrayList;

public class PhoneBookApplication implements WindowListener, ActionListener {

    ArrayList< Person> phonebook= new ArrayList<>();
    Frame f;
    Panel left,Right,Right1;
    Button add, showAll, searchButton, clear;

    TextField name, adress,phone,search;
    Label namelabel, adresslabel,phonelabel;
    TextArea searchResult;


    public PhoneBookApplication() {
        f = new Frame("PhoneBookApplication");

        left=new Panel();
        Right=new Panel();
        Right1=new Panel();

        name = new TextField("");
        adress = new TextField("");
        phone= new TextField("");
        search = new TextField("");
        searchResult =new TextArea();

        namelabel = new Label("Name");
        adresslabel = new Label("Adress");
        phonelabel= new Label("Phone");

        add = new Button("Add new Person");
        add.setActionCommand("1");
        showAll = new Button("Show Phone book");
        showAll.setActionCommand("2");
        clear = new Button("Clear");
        clear.setActionCommand("3");

        searchButton = new Button("Search");
        searchButton.setActionCommand("4");

    }

    public void launchFrame() {
        f.addWindowListener(this);
        f.setSize(600, 500);
        f.setResizable(false);
        f.setBackground(Color.green);
        f.setLayout(null);

        left.setBounds(100,50,200,240);
        left.setLayout(new GridLayout(0,1));
        left.add(name);
        left.add(adress);
        left.add(phone);

        f.add(left);
        left.setBackground(Color.RED);

        Right.setBounds(320,50,260,170);
        Right.setLayout(new GridLayout(0,1));
        Right.add(add);
        Right.add(showAll);
        Right.add(clear);
        add.addActionListener(this);
        showAll.addActionListener(this);
        clear.addActionListener(this);

        Right.setBackground(Color.yellow);
        f.add(Right);

        Right1.setBounds(320,300, 260,130);
        Right1.setLayout(new GridLayout(0,1));
        Right1.add(search);
        Right1.add(searchButton);
        f.add(Right1);
        searchButton.addActionListener(this);


     // without using panel
        searchResult.setBounds(17,300,285,180);
        f.add(searchResult);


        namelabel.setBounds(20,80,40,10);
           f.add(namelabel);

        adresslabel.setBounds(20,160,40,10);
        f.add(adresslabel);

        phonelabel.setBounds(20,230,40,10);
        f.add(phonelabel);

        f.setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand() == "1") {
       String s1 = name.getText();
            String s2 = adress.getText();
            String s3 = phone.getText();

             phonebook.add(new Person(s1,s2,s3));

        }

        else if (e.getActionCommand() == "2") {
            if (phonebook.size()==0){
                searchResult.setText("phonebook is empty");
            }
            else {

               // for (int i = 0; i < phonebook.size(); i++) {
           for (Person P: phonebook){
                    searchResult.append(P.toString()+"\n");

                }

            }
        }
        else if (e.getActionCommand() == "3") {
            name.setText("");
            adress.setText("");
            phone.setText("");
            searchResult.setText("");
            search.setText("");

        }
        else if (e.getActionCommand() == "4") {
            if (phonebook.size()==0){
                searchResult.setText("phonebook is empty");
            }
            else {
                String s1 = search.getText();
                boolean found = false;
                for (Person P : phonebook) {
                    if (P.name.equals(s1)) {
                        searchResult.setText(P.toString());
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    searchResult.setText(s1 + " is not found");
                }


            }

        }

    }

    public static void main(String[] args) {
        PhoneBookApplication p = new PhoneBookApplication();
        p.launchFrame();
    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }


}
