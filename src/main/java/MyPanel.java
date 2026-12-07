import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


class MyPanel extends JPanel {
    JLabel l1,l2,l3,l4,l5;

    // added >
    JLabel labLabel; 
    JComboBox<String> labSub; 
    JPanel Subject; 
    JButton syncRefresh; 
    JButton prevBtn, nextBtn; // added code
    // < added

    JButton jb1,jb2,jb3,jb4;
    JTextField tf1,tf2;
    JPasswordField tf3;
    MyPanel() {
        this.setLayout(null);
        this.setPreferredSize(new Dimension(420,420));
        l4 = new JLabel("ADMIN LOGIN");
        l4.setBounds(135,20,150,50);
        l4.setFont(l4.getFont().deriveFont(Font.BOLD));
        l4.setFont(l4.getFont().deriveFont(20f));
        l3 = new JLabel("Password");
        l3.setBounds(130,95,150,30);
        tf3 = new JPasswordField(15);
        tf3.setBounds(130,120,150,30);
        jb3 = new JButton("Submit");
        jb3.setBounds(130,170,150,30);
        jb3.setActionCommand("admin_submit");
        jb4 = new JButton("Back to Log in ?");
        jb4.setBounds(130,300,150,25);
        jb4.setBorderPainted(false);
        jb4.setContentAreaFilled(false);
        jb4.setForeground(Color.blue);
        jb4.setActionCommand("back");
        this.add(l3);
        this.add(l4);
        this.add(jb3);
        this.add(tf3);
        this.add(jb4);
    }
    MyPanel(String pname) {
        this.setName(pname);
        this.setLayout(null);
        this.setPreferredSize(new Dimension(420,420));
        tf1 = new JTextField();
        tf1.setBounds(130,120,150,25);
        tf2 = new JTextField();
        tf2.setBounds(130,170,150,25);
        l1 = new JLabel("Name");
        l1.setBounds(130,95,150,30);
        l2 = new JLabel("USN");
        l2.setBounds(130,145,150,30);

        // added >

        //Subject = new JPanel(new FlowLayout(FlowLayout.LEFT,5,0));
        Subject = new JPanel(new GridLayout(2, 1, 0, 2));

        JPanel subRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));

        // 1. Prev Button
        prevBtn = new JButton("<");
        prevBtn.setMargin(new Insets(0, 5, 0, 5)); // Make button compact
        prevBtn.setActionCommand("prev_sem");
        subRow.add(prevBtn);

        labLabel = new JLabel("Lab: "); Subject.add(labLabel);
        labLabel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));


        //
        String USN = tf2.getText();
        AppBackend ab1 = new AppBackend();
        Map<String,String> stuData = ab1.getData(" ", USN.toUpperCase(), "");
        //
        String sem = stuData.getOrDefault("Sem", "1");
        List<String> subjects = HelperFunctions.getSemSubjects(sem); //AppBackend.configMap.getOrDefault("Subject", new ArrayList<>());
        if (subjects.isEmpty()) subjects.add("No Labs Found");

        labSub = new JComboBox<>(subjects.toArray(new String[0]));
        labSub.setMaximumRowCount(12); // Maximum items displayed before ScrollPane acts 
        labSub.setSelectedIndex(subjects.size()-1);
        labSub.setPreferredSize(new Dimension(170, 25)); // added code to limit width
        subRow.add(labSub);

        final boolean[] isFiltering = {false};
        
        // added code ->
        labSub.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
                if (isFiltering[0]) {
                    return;
                }

                String USN = tf2.getText().toUpperCase();
                String lastUSN = (String) tf2.getClientProperty("lastUSN");
                String sem = "1";
                
                if (!USN.equals(lastUSN) && !USN.trim().isEmpty()) {
                    AppBackend ab1 = new AppBackend();
                    Map<String,String> stuData = ab1.getData(" ", USN, "");
                    sem = stuData.getOrDefault("Sem", "1");
                    tf2.putClientProperty("lastUSN", USN);
                } else {
                    String currentLabel = labLabel.getText();
                    if (currentLabel.contains("Sem")) {
                        try { 
                            sem = currentLabel.split("(?i)Sem")[1].replaceAll("\\D+", "");
                        } catch (Exception ex) { sem = "1"; }
                    } else {
                        sem = "1";
                    }
                }

                labLabel.setText("Lab (Sem " + sem + ") : ");
                
                List<String> subjects = HelperFunctions.getSemSubjects(sem);
                if (subjects.size() == 1 && subjects.get(0).equals("OTHERS")) {
                    subjects.add(0, "No Labs Found");
                }
                labSub.setModel(new DefaultComboBoxModel<>(subjects.toArray(new String[0])));
            }
            @Override public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}
            @Override public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
        });
        // <- added code

        // labSub.actionPerformed(ee -> {});

        nextBtn = new JButton(">");
        nextBtn.setMargin(new Insets(0, 5, 0, 5));
        nextBtn.setActionCommand("next_sem");
        subRow.add(nextBtn);

        Subject.add(subRow);

        // Subject.setBounds(130, 205, 180, 30);
        Subject.setBounds(80, 205, 340, 60); // fixed width to prevent wrapping
        // < added

        // Refresh button
        syncRefresh = new JButton("\u27F3");
        syncRefresh.setActionCommand("sync_refresh");
        syncRefresh.setBounds(280,290,50,25);
        this.add(syncRefresh);

        l5 = new JLabel("LOGIN");
        l5.setBounds(155,20,150,50);
        l5.setFont(l5.getFont().deriveFont(Font.BOLD));
        l5.setFont(l5.getFont().deriveFont(30f));
        jb1 = new JButton("Submit");
        jb1.setBounds(130,290,100,25);   // 220 -> 270 -> 290
        jb1.setActionCommand("login_submit");
        jb2 = new JButton("Log In as Admin ?");
        jb2.setBounds(130,350,150,25);   // 300 -> 330 -> 350
        jb2.setBorderPainted(false);
        jb2.setContentAreaFilled(false);
        jb2.setForeground(Color.blue);
        jb2.setActionCommand("admin_panel");
        this.add(jb1);
        this.add(jb2);
        this.add(tf1);
        this.add(tf2);
        this.add(l1);
        this.add(l2);
        this.add(Subject);
        this.add(l5);
    }
}
