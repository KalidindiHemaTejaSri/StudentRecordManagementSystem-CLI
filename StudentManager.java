import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    // Add student with auto-generated ID
    public Student addStudent(String name, double marks) {
        Student s = new Student(nextId++, name, marks);
        students.add(s);
        return s;
    }

    // Return a copy to avoid external modification
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    // Update name,marks (null means don't change)
    public boolean updateStudent(int id, String name, Double marks) {
        Student s = findById(id);
        if (s == null) return false;
        if (name != null) s.setName(name);
        if (marks != null) s.setMarks(marks);
        return true;
    }

    public boolean deleteStudent(int id) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Sorting helpers
    public void sortById() {
        students.sort(Comparator.comparingInt(Student::getId));
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortByMarksDesc() {
        students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
    }
}
