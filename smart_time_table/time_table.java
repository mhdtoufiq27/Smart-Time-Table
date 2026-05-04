import java.util.*;

class Subject {
    String name;
    String teacher;
    String room;

    public Subject(String name, String teacher, String room) {
        this.name = name;
        this.teacher = teacher;
        this.room = room;
    }
}

public class time_table {

    static Subject[] subjects;
    static String[] slots;
    static Map<String, Subject> timetable = new HashMap<>();

    // Check if safe to assign subject to slot
    static boolean isSafe(Subject sub, String slot) {
        for (Map.Entry<String, Subject> entry : timetable.entrySet()) {
            if (entry.getKey().equals(slot)) {
                return false; // slot already occupied
            }

            Subject assigned = entry.getValue();

            // Same teacher conflict
            if (assigned.teacher.equals(sub.teacher) && entry.getKey().equals(slot)) {
                return false;
            }

            // Same room conflict
            if (assigned.room.equals(sub.room) && entry.getKey().equals(slot)) {
                return false;
            }
        }
        return true;
    }

    // Backtracking function
    static boolean backtrack(int index) {
        if (index == subjects.length) {
            return true; // all assigned
        }

        Subject current = subjects[index];

        for (String slot : slots) {
            if (isSafe(current, slot)) {
                timetable.put(slot, current);

                if (backtrack(index + 1)) {
                    return true;
                }

                // Undo assignment
                timetable.remove(slot);
            }
        }
        return false;
    }

    // Generate timetable
    static void generateTimetable() {
        if (backtrack(0)) {
            System.out.println("Generated Timetable:");
            for (String slot : timetable.keySet()) {
                Subject s = timetable.get(slot);
                System.out.println(slot + " -> " + s.name +
                        " | Teacher: " + s.teacher +
                        " | Room: " + s.room);
            }
        } else {
            System.out.println("No valid timetable found.");
        }
    }

    public static void main(String[] args) {

        subjects = new Subject[]{
                new Subject("Math", "T1", "R1"),
                new Subject("Physics", "T2", "R2"),
                new Subject("Chemistry", "T1", "R3"),
                new Subject("Biology", "T3", "R1")
        };

        slots = new String[]{"Slot1", "Slot2", "Slot3", "Slot4"};

        generateTimetable();
    }
}