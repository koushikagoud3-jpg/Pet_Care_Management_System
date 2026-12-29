import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PetCareManagementSystem {
    static ArrayList<Pet> pets = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static JTextArea content = new JTextArea();
    static JLabel status = new JLabel("Status: System Ready | Pet Care Management System");

    static class Pet {
        String name, type, owner;
        int age;

        Pet(String n, String t, int a, String o) {
            name = n; type = t; age = a; owner = o;
        }
    }

    static class Appointment {
        String pet, type, date;

        Appointment(String p, String t, String d) {
            pet = p; type = t; date = d;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PetCareManagementSystem::createUI);
    }
    
    static void createUI() {
        JFrame f = new JFrame("Pet Care Management System");
        f.setSize(1050, 650);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(31, 117, 96));
        header.setBorder(BorderFactory.createEmptyBorder(18, 30, 18, 30));

        JLabel title = new JLabel("🐾  Pet Care Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel sub = new JLabel(
            "Your Complete Companion for Pet Healthcare & Appointments"
        );
        sub.setForeground(Color.WHITE);
        sub.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel ht = new JPanel(new GridLayout(2, 1));
        ht.setOpaque(false);
        ht.add(title);
        ht.add(sub);
        header.add(ht, BorderLayout.WEST);
        f.add(header, BorderLayout.NORTH);

        // Left menu
        JPanel side = new JPanel();
        side.setBackground(new Color(235, 242, 247));
        side.setPreferredSize(new Dimension(220, 0));
        side.setBorder(BorderFactory.createEmptyBorder(18, 15, 15, 15));
        side.setLayout(new GridLayout(0, 1, 8, 8));

        JLabel menu = new JLabel("MAIN MENU");
        menu.setForeground(new Color(80, 110, 140));
        menu.setFont(new Font("Arial", Font.BOLD, 13));
        side.add(menu);

        JButton dash = button("Dashboard");
        JButton add = button("+ Add Pet");
        JButton view = button("View Pets");
        JButton book = button("Book Appointment");
        JButton apps = button("View Appointments");
        JButton exit = button("Exit System");

        side.add(dash);
        side.add(add);
        side.add(view);
        side.add(book);
        side.add(apps);
        side.add(new JLabel());
        side.add(exit);
        f.add(side, BorderLayout.WEST);

        // Main area
        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(new Color(248, 250, 252));
        center.setBorder(BorderFactory.createEmptyBorder(30, 30, 15, 30));

        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(Color.WHITE);
        welcome.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 225, 232)),
            BorderFactory.createEmptyBorder(22, 25, 22, 25)
        ));

        JLabel wt = new JLabel("Welcome to Pet Care Management System");
        wt.setFont(new Font("Arial", Font.BOLD, 22));
        wt.setForeground(new Color(31, 117, 96));

        JLabel wd = new JLabel(
            "Manage your pets, record details, and schedule appointments easily."
        );
        wd.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel w = new JPanel(new GridLayout(2, 1));
        w.setOpaque(false);
        w.add(wt);
        w.add(wd);
        welcome.add(w, BorderLayout.CENTER);
        center.add(welcome, BorderLayout.NORTH);

        // Dashboard cards
        JPanel cards = new JPanel(new GridLayout(2, 2, 18, 18));
        cards.setOpaque(false);

        cards.add(card(
            "+ Add Pet",
            "Register a new pet into your records",
            e -> addPet()
        ));

        cards.add(card(
            "View Pets",
            "Browse all registered pet details",
            e -> viewPets()
        ));

        cards.add(card(
            "Book Appointment",
            "Schedule a veterinary appointment",
            e -> bookAppointment()
        ));

        cards.add(card(
            "View Appointments",
            "Check all booked appointments",
            e -> viewAppointments()
        ));

        center.add(cards, BorderLayout.CENTER);

        content.setEditable(false);
        content.setFont(new Font("Arial", Font.PLAIN, 14));
        content.setLineWrap(true);
        content.setWrapStyleWord(true);
        content.setText("Choose an action from the menu to get started.");

        JScrollPane scroll = new JScrollPane(content);
        scroll.setPreferredSize(new Dimension(0, 110));
        center.add(scroll, BorderLayout.SOUTH);

        f.add(center, BorderLayout.CENTER);

        // Bottom status bar
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(new Color(235, 242, 247));
        bottom.setBorder(BorderFactory.createEmptyBorder(6, 20, 6, 20));
        bottom.add(status, BorderLayout.WEST);
        f.add(bottom, BorderLayout.SOUTH);

        // Menu actions
        add.addActionListener(e -> addPet());
        view.addActionListener(e -> viewPets());
        book.addActionListener(e -> bookAppointment());
        apps.addActionListener(e -> viewAppointments());
        dash.addActionListener(e -> dashboard());
        exit.addActionListener(e -> System.exit(0));

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    static JButton button(String text) {
        JButton b = new JButton(text);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(new Font("Arial", Font.PLAIN, 14));
        b.setBackground(Color.WHITE);
        return b;
    }

    // Fixed card method: directly receives the button action.
    static JPanel card(String title, String desc, ActionListener action) {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(Color.WHITE);

        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 225, 232)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Arial", Font.BOLD, 17));
        t.setForeground(new Color(31, 117, 96));

        JLabel d = new JLabel("<html>" + desc + "</html>");
        d.setForeground(new Color(100, 120, 145));

        p.add(t, BorderLayout.NORTH);
        p.add(d, BorderLayout.CENTER);

        JButton open = new JButton("Open Module →");
        open.addActionListener(action);
        p.add(open, BorderLayout.SOUTH);

        return p;
    }

    static void addPet() {
        JTextField n = new JTextField();
        JTextField t = new JTextField();
        JTextField a = new JTextField();
        JTextField o = new JTextField();

        Object[] fields = {
            "Pet Name:", n,
            "Pet Type:", t,
            "Pet Age:", a,
            "Owner Name:", o
        };

        if (JOptionPane.showConfirmDialog(
                null, fields, "Add Pet",
                JOptionPane.OK_CANCEL_OPTION)
                == JOptionPane.OK_OPTION) {

            try {
                pets.add(new Pet(
                    n.getText(),
                    t.getText(),
                    Integer.parseInt(a.getText()),
                    o.getText()
                ));

                content.setText(
                    "Pet added successfully!\n\n" +
                    "Name: " + n.getText() +
                    "\nType: " + t.getText() +
                    "\nAge: " + a.getText() +
                    "\nOwner: " + o.getText()
                );

                status.setText("Status: Pet added successfully");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null, "Please enter a valid age."
                );
            }
        }
    }

    static void viewPets() {
        if (pets.isEmpty()) {
            content.setText("No pets added yet.");
            return;
        }

        StringBuilder s = new StringBuilder("REGISTERED PETS\n\n");
        int i = 1;

        for (Pet p : pets) {
            s.append(i++).append(". ")
             .append(p.name).append(" | ")
             .append(p.type).append(" | Age: ")
             .append(p.age).append(" | Owner: ")
             .append(p.owner).append("\n");
        }

        content.setText(s.toString());
    }

    static void bookAppointment() {
        JTextField p = new JTextField();
        JTextField t = new JTextField();
        JTextField d = new JTextField();

        Object[] fields = {
            "Pet Name:", p,
            "Appointment Type:", t,
            "Appointment Date:", d
        };

        if (JOptionPane.showConfirmDialog(
                null, fields, "Book Appointment",
                JOptionPane.OK_CANCEL_OPTION)
                == JOptionPane.OK_OPTION) {

            appointments.add(new Appointment(
                p.getText(), t.getText(), d.getText()
            ));

            content.setText(
                "Appointment booked successfully!\n\n" +
                "Pet: " + p.getText() +
                "\nType: " + t.getText() +
                "\nDate: " + d.getText()
            );

            status.setText(
                "Status: Appointment booked successfully"
            );
        }
    }

    static void viewAppointments() {
        if (appointments.isEmpty()) {
            content.setText("No appointments booked yet.");
            return;
        }

        StringBuilder s =
            new StringBuilder("BOOKED APPOINTMENTS\n\n");

        int i = 1;

        for (Appointment a : appointments) {
            s.append(i++).append(". ")
             .append(a.pet).append(" | ")
             .append(a.type).append(" | Date: ")
             .append(a.date).append("\n");
        }

        content.setText(s.toString());
    }

    static void dashboard() {
        content.setText(
            "Welcome to Pet Care Management System!\n\n" +
            "Use the menu to add pets and manage appointments."
        );
    }
}