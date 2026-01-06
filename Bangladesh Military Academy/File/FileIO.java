package File;

import java.io.*;
import java.util.*;
import java.util.ArrayList;

import Entity.*;

public class FileIO {

    // ============================================================
    // (A) OLD VERSION (ArrayList<Cadet>, ArrayList<Officer>)
    // তোমার আগের প্রোজেক্ট/GUI যেন নষ্ট না হয় তাই রেখে দিলাম
    // ============================================================
    public static void loadFromFile(ArrayList<Cadet> cadets, ArrayList<Officer> officers) {

        // ---- Load Cadets ----
        try {
            File f = new File("./File/cadets.txt");
            if (f.exists()) {
                Scanner sc = new Scanner(f);

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    // name;age;rank;id;programName;duration;workoutName;hours
                    String[] d = line.split(";");

                    String name = d[0];
                    int age = Integer.parseInt(d[1]);
                    String rank = d[2];
                    String id = d[3];

                    TrainingProgram tp = null;
                    if (d.length >= 6 && !d[4].equals("-")) {
                        tp = new TrainingProgram(d[4], Integer.parseInt(d[5]));
                    }

                    Workout wo = null;
                    if (d.length >= 8 && !d[6].equals("-")) {
                        wo = new Workout(d[6], Integer.parseInt(d[7]));
                    }

                    cadets.add(new Cadet(name, age, rank, id, tp, wo));
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Cadet load error: " + e.getMessage());
        }

        // ---- Load Officers ----
        try {
            File f = new File("./File/officers.txt");
            if (f.exists()) {
                Scanner sc = new Scanner(f);

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    // name;age;rank;id;unit
                    String[] d = line.split(";");

                    officers.add(new Officer(d[0], Integer.parseInt(d[1]), d[2], d[3], d[4]));
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Officer load error: " + e.getMessage());
        }
    }

    public static void saveChangesInFile(ArrayList<Cadet> cadets, ArrayList<Officer> officers) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("./File/cadets.txt"));

            for (Cadet c : cadets) {
                String progName = "-";
                String duration = "-";
                if (c.getTrainingProgram() != null) {
                    progName = c.getTrainingProgram().getProgramName();
                    duration = "" + c.getTrainingProgram().getDuration();
                }

                String wname = "-";
                String hours = "-";
                if (c.getWorkout() != null) {
                    wname = c.getWorkout().getWorkoutName();
                    hours = "" + c.getWorkout().getHours();
                }

                bw.write(c.getName() + ";" + c.getAge() + ";" + c.getRank() + ";" + c.getId()
                        + ";" + progName + ";" + duration + ";" + wname + ";" + hours);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Cadet save error: " + e.getMessage());
        }

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("./File/officers.txt"));
            for (Officer o : officers) {
                bw.write(o.getName() + ";" + o.getAge() + ";" + o.getRank() + ";" + o.getId() + ";" + o.getUnit());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Officer save error: " + e.getMessage());
        }
    }


    // ============================================================
    // (B) NEW VERSION (Person[] members)
    // তোমার নতুন screenshot-style GUI এর জন্য
    // ============================================================

    public static void loadFromFile(Person[] members) {

        // --- Load Cadets (index based) ---
        try {
            File f = new File("./File/cadets.txt");
            if (f.exists()) {
                Scanner sc = new Scanner(f);

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    // index;name;age;rank;id;programName;duration;workoutName;hours
                    String[] d = line.split(";");

                    int idx = Integer.parseInt(d[0]);
                    String name = d[1];
                    int age = Integer.parseInt(d[2]);
                    String rank = d[3];
                    String id = d[4];

                    TrainingProgram tp = null;
                    if (d.length >= 7 && !d[5].equals("-")) {
                        tp = new TrainingProgram(d[5], Integer.parseInt(d[6]));
                    }

                    Workout wo = null;
                    if (d.length >= 9 && !d[7].equals("-")) {
                        wo = new Workout(d[7], Integer.parseInt(d[8]));
                    }

                    if (idx >= 0 && idx < members.length) {
                        members[idx] = new Cadet(name, age, rank, id, tp, wo);
                    }
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Cadet(index) load error: " + e.getMessage());
        }

        // --- Load Officers (index based) ---
        try {
            File f = new File("./File/officers.txt");
            if (f.exists()) {
                Scanner sc = new Scanner(f);

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    // index;name;age;rank;id;unit
                    String[] d = line.split(";");

                    int idx = Integer.parseInt(d[0]);
                    String name = d[1];
                    int age = Integer.parseInt(d[2]);
                    String rank = d[3];
                    String id = d[4];
                    String unit = d[5];

                    if (idx >= 0 && idx < members.length) {
                        members[idx] = new Officer(name, age, rank, id, unit);
                    }
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Officer(index) load error: " + e.getMessage());
        }
    }


    public static void saveChangesInFile(Person[] members) {

        try {
            BufferedWriter cadetBW = new BufferedWriter(new FileWriter("./File/cadets.txt"));
            BufferedWriter officerBW = new BufferedWriter(new FileWriter("./File/officers.txt"));

            for (int i = 0; i < members.length; i++) {
                if (members[i] == null) continue;

                if (members[i] instanceof Cadet) {
                    Cadet c = (Cadet) members[i];

                    String progName = "-";
                    String duration = "-";
                    if (c.getTrainingProgram() != null) {
                        progName = c.getTrainingProgram().getProgramName();
                        duration = "" + c.getTrainingProgram().getDuration();
                    }

                    String wname = "-";
                    String hours = "-";
                    if (c.getWorkout() != null) {
                        wname = c.getWorkout().getWorkoutName();
                        hours = "" + c.getWorkout().getHours();
                    }

                    cadetBW.write(i + ";" + c.getName() + ";" + c.getAge() + ";" + c.getRank() + ";" + c.getId()
                            + ";" + progName + ";" + duration + ";" + wname + ";" + hours);
                    cadetBW.newLine();
                }

                else if (members[i] instanceof Officer) {
                    Officer o = (Officer) members[i];

                    officerBW.write(i + ";" + o.getName() + ";" + o.getAge() + ";" + o.getRank() + ";" + o.getId()
                            + ";" + o.getUnit());
                    officerBW.newLine();
                }
            }

            cadetBW.close();
            officerBW.close();

        } catch (Exception e) {
            System.out.println("Save(index) error: " + e.getMessage());
        }
    }
}
