package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.*;
import File.FileIO;

public class AcademyManagerPage extends JFrame implements ActionListener {

    Font font15 = new Font("Consolas", Font.PLAIN, 15);
    Font fontBold15 = new Font("Consolas", Font.BOLD, 15);

    JLabel title;
    JLabel idxLbl, nameLbl, ageLbl, rankLbl, idLbl, tpLbl, woLbl, unitLbl;

    JTextField idxTF, nameTF, ageTF, rankTF, idTF;
    JTextField tpTF, woTF, unitTF;

    JButton createCadetBtn, createOfficerBtn;
    JButton updateBtn, removeBtn;
    JButton clearBtn;
    JTextField searchIdxTF;
    JButton searchIdxBtn, saveBtn;

    JTextArea screen;

    Person[] members = new Person[100];

    public AcademyManagerPage() {
        super("Bangladesh Military Academy - Manager");

        setSize(900, 600);
        setLocation(200, 60);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        setLayout(null);

        
        setContentPane(new JLabel(new ImageIcon("images/bg.jpg")));

     
        title = new JLabel("Bangladesh Military Academy Management");
        title.setBounds(10, 10, 350, 30);
        title.setFont(fontBold15);
        add(title);

        searchIdxTF = new JTextField();
        searchIdxTF.setBounds(410, 10, 150, 30);
        searchIdxTF.setFont(font15);
        add(searchIdxTF);

        searchIdxBtn = new JButton("Search Index");
        searchIdxBtn.setBounds(570, 10, 150, 30);
        searchIdxBtn.setFont(fontBold15);
        searchIdxBtn.setBackground(new Color(0, 255, 180));
        searchIdxBtn.addActionListener(this);
        add(searchIdxBtn);

        saveBtn = new JButton("Save Changes");
        saveBtn.setBounds(730, 10, 150, 30);
        saveBtn.setFont(fontBold15);
        saveBtn.setBackground(Color.YELLOW);
        saveBtn.addActionListener(this);
        add(saveBtn);

        JLabel section1 = new JLabel("Create / Edit Member");
        section1.setBounds(10, 55, 250, 25);
        section1.setFont(fontBold15);
        add(section1);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(250, 52, 120, 28);
        clearBtn.setFont(fontBold15);
        clearBtn.addActionListener(this);
        add(clearBtn);

        idxLbl = makeLabel("Array Index", 10, 90);
        idxTF  = makeTF(160, 90);

        idLbl  = makeLabel("ID", 10, 130);
        idTF   = makeTF(160, 130);

        nameLbl = makeLabel("Name", 10, 170);
        nameTF  = makeTF(160, 170);

        ageLbl  = makeLabel("Age", 10, 210);
        ageTF   = makeTF(160, 210);

        rankLbl = makeLabel("Rank", 10, 250);
        rankTF  = makeTF(160, 250);

        tpLbl = makeLabel("Training Program", 10, 290);
        tpTF  = makeTF(160, 290);
        tpTF.setText("Commando, 6");

        woLbl = makeLabel("Workout", 10, 330);
        woTF  = makeTF(160, 330);
        woTF.setText("PushUp, 2");

        unitLbl = makeLabel("Unit (Officer)", 10, 370);
        unitTF  = makeTF(160, 370);
        unitTF.setText("Signals");
		
        createCadetBtn = new JButton("Create Cadet");
        createCadetBtn.setBounds(10, 420, 360, 35);
        createCadetBtn.setFont(fontBold15);
        createCadetBtn.setBackground(new Color(0, 255, 180));
        createCadetBtn.addActionListener(this);
        add(createCadetBtn);

        createOfficerBtn = new JButton("Create Officer");
        createOfficerBtn.setBounds(10, 460, 360, 35);
        createOfficerBtn.setFont(fontBold15);
        createOfficerBtn.setBackground(new Color(0, 255, 180));
        createOfficerBtn.addActionListener(this);
        add(createOfficerBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(10, 505, 175, 35);
        updateBtn.setFont(fontBold15);
        updateBtn.setBackground(new Color(66, 179, 255));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(this);
        add(updateBtn);

        removeBtn = new JButton("Remove");
        removeBtn.setBounds(195, 505, 175, 35);
        removeBtn.setFont(fontBold15);
        removeBtn.setBackground(Color.RED);
        removeBtn.setForeground(Color.WHITE);
        removeBtn.addActionListener(this);
        add(removeBtn);

        screen = new JTextArea();
        screen.setFont(font15);
        screen.setEditable(false);
        JScrollPane sp = new JScrollPane(screen);
        sp.setBounds(390, 50, 490, 490);
        add(sp);

        FileIO.loadFromFile(members);

        screen.setText("");
       

        setVisible(true);
    }

    private JLabel makeLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 150, 30);
        l.setFont(fontBold15);
        add(l);
        return l;
    }

    private JTextField makeTF(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 210, 30);
        tf.setFont(font15);
        add(tf);
        return tf;
    }

    private boolean isInt(String s) {
        try { Integer.parseInt(s.trim()); return true; }
        catch(Exception e){ return false; }
    }

    private void clearAllFields() {
        idxTF.setText("");
        idTF.setText("");
        nameTF.setText("");
        ageTF.setText("");
        rankTF.setText("");
        tpTF.setText("Commando, 6");
        woTF.setText("PushUp, 2");
        unitTF.setText("Signals");
    }

    private void updateScreenAll() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < members.length; i++) {
            if (members[i] != null) {
                sb.append("========= Index: ").append(i).append(" =========\n");
                sb.append(members[i].getPerson());

                if (members[i] instanceof Cadet) {
                    Cadet c = (Cadet) members[i];
                    sb.append("--------- CADET DETAILS ---------\n");
                    if (c.getTrainingProgram() != null) sb.append(c.getTrainingProgram().getTrainingProgram());
                    if (c.getWorkout() != null) sb.append(c.getWorkout().getWorkout());
                }
                else if (members[i] instanceof Officer) {
                    Officer o = (Officer) members[i];
                    sb.append("--------- OFFICER DETAILS --------\n");
                    sb.append("Unit: ").append(o.getUnit()).append("\n");
                }

                sb.append("=================================\n\n");
            }
        }

        screen.setText(sb.toString()); // 
    }

    private void showIndexOnly(int idx) {
        if (idx < 0 || idx >= members.length || members[idx] == null) {
            screen.setText("");
            JOptionPane.showMessageDialog(this, "No member found at Index: " + idx);
            return;
        }

        Person p = members[idx];
        StringBuilder sb = new StringBuilder();

        sb.append("========= Index: ").append(idx).append(" =========\n");
        sb.append(p.getPerson());

        if (p instanceof Cadet) {
            Cadet c = (Cadet) p;
            sb.append("--------- CADET DETAILS ---------\n");
            if (c.getTrainingProgram() != null) sb.append(c.getTrainingProgram().getTrainingProgram());
            if (c.getWorkout() != null) sb.append(c.getWorkout().getWorkout());
        }
        else if (p instanceof Officer) {
            Officer o = (Officer) p;
            sb.append("--------- OFFICER DETAILS --------\n");
            sb.append("Unit: ").append(o.getUnit()).append("\n");
        }

        sb.append("=================================\n");
        screen.setText(sb.toString());
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearBtn) {
            clearAllFields();
            screen.setText(""); 
        }

        else if (e.getSource() == saveBtn) {
            FileIO.saveChangesInFile(members);
            JOptionPane.showMessageDialog(this, "Saved Successfully!");
        }

        else if (e.getSource() == searchIdxBtn) {
            String s = searchIdxTF.getText().trim();
            if (!isInt(s)) {
                JOptionPane.showMessageDialog(this, "Enter a valid Index number!");
                return;
            }
            int idx = Integer.parseInt(s);
            showIndexOnly(idx);
        }

        else if (e.getSource() == createCadetBtn) {
            if (!validateCommon()) return;

            int idx = Integer.parseInt(idxTF.getText().trim());
            if (idx < 0 || idx >= members.length) {
                JOptionPane.showMessageDialog(this, "Index must be 0 to " + (members.length - 1));
                return;
            }

            TrainingProgram tp = parseTrainingProgram(tpTF.getText().trim());
            Workout wo = parseWorkout(woTF.getText().trim());

            Cadet c = new Cadet(
                    nameTF.getText().trim(),
                    Integer.parseInt(ageTF.getText().trim()),
                    rankTF.getText().trim(),
                    idTF.getText().trim(),
                    tp,
                    wo
            );

            members[idx] = c;
            JOptionPane.showMessageDialog(this, "Cadet Created at Index: " + idx);

            updateScreenAll();
        }
        else if (e.getSource() == createOfficerBtn) {
            if (!validateCommon()) return;

            int idx = Integer.parseInt(idxTF.getText().trim());
            if (idx < 0 || idx >= members.length) {
                JOptionPane.showMessageDialog(this, "Index must be 0 to " + (members.length - 1));
                return;
            }

            String unit = unitTF.getText().trim();
            if (unit.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Unit is required for Officer!");
                return;
            }

            Officer o = new Officer(
                    nameTF.getText().trim(),
                    Integer.parseInt(ageTF.getText().trim()),
                    rankTF.getText().trim(),
                    idTF.getText().trim(),
                    unit
            );

            members[idx] = o;
            JOptionPane.showMessageDialog(this, "Officer Created at Index: " + idx);
            updateScreenAll();
        }

        else if (e.getSource() == updateBtn) {
            String s = idxTF.getText().trim();
            if (!isInt(s)) { JOptionPane.showMessageDialog(this, "Enter Array Index for Update!"); return; }
            int idx = Integer.parseInt(s);

            if (idx < 0 || idx >= members.length || members[idx] == null) {
                JOptionPane.showMessageDialog(this, "No member found at this index!");
                return;
            }

            Person p = members[idx];

            p.setName(nameTF.getText().trim());
            p.setAge(Integer.parseInt(ageTF.getText().trim()));
            p.setRank(rankTF.getText().trim());
            p.setId(idTF.getText().trim());

            if (p instanceof Cadet) {
                Cadet c = (Cadet) p;
                c.setTrainingProgram(parseTrainingProgram(tpTF.getText().trim()));
                c.setWorkout(parseWorkout(woTF.getText().trim()));
            } else if (p instanceof Officer) {
                Officer o = (Officer) p;
                o.setUnit(unitTF.getText().trim());
            }

            JOptionPane.showMessageDialog(this, "Updated Index: " + idx);
            updateScreenAll();
        }

        else if (e.getSource() == removeBtn) {
            String s = idxTF.getText().trim();
            if (!isInt(s)) { JOptionPane.showMessageDialog(this, "Enter Array Index for Remove!"); return; }
            int idx = Integer.parseInt(s);

            if (idx < 0 || idx >= members.length || members[idx] == null) {
                JOptionPane.showMessageDialog(this, "No member found at this index!");
                return;
            }

            if (JOptionPane.showConfirmDialog(this, "Remove member at Index " + idx + " ?",
                    "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                members[idx] = null;
                JOptionPane.showMessageDialog(this, "Removed!");
                updateScreenAll();
            }
        }
    }

    private boolean validateCommon() {
        if (!isInt(idxTF.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Array Index must be number!");
            return false;
        }
        if (idTF.getText().trim().isEmpty() ||
                nameTF.getText().trim().isEmpty() ||
                rankTF.getText().trim().isEmpty() ||
                ageTF.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill Index, ID, Name, Age, Rank");
            return false;
        }
        if (!isInt(ageTF.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Age must be number!");
            return false;
        }
        return true;
    }

    private TrainingProgram parseTrainingProgram(String s) {
        if (s == null || s.isEmpty() || !s.contains(",")) return null;
        try {
            String[] x = s.split(",");
            return new TrainingProgram(x[0].trim(), Integer.parseInt(x[1].trim()));
        } catch (Exception ex) {
            return null;
        }
    }

    private Workout parseWorkout(String s) {
        if (s == null || s.isEmpty() || !s.contains(",")) return null;
        try {
            String[] x = s.split(",");
            return new Workout(x[0].trim(), Integer.parseInt(x[1].trim()));
        } catch (Exception ex) {
            return null;
        }
    }

    public static void main(String[] args) {
        new AcademyManagerPage();
    }
}
