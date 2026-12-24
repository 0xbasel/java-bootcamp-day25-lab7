package me.basel.javabootcampday25lab7.Service;

import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday25lab7.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final InstructorService instructorService;

    private final List<Student> students = new ArrayList<>();

    public List<Student> getAllStudents() {
        return students;
    }

    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                return false;   // to prevent duplicate IDs
            }
        }

        student.setInstructorId(null);  // just in case the user entered something else
        students.add(student);
        return true;
    }

    public boolean updateStudent(String id, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                student.setId(id);  // just to make sure the ID of the updated student matches the old student
                student.setInstructorId(students.get(i).getInstructorId());  // only changed by assign instructor
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                students.remove(s);
                return true;
            }
        }
        return false;
    }

    /*
    1 => assigned
    2 => instructor already assigned to this student
    3 => instructor id not found
    -1 => student id not found
     */
    public int assignInstructor(String studentId, String instructorId) {
        for (Student s : students) {
            if (s.getId().equals(studentId)) {
                if (instructorService.getInstructorById(instructorId) == null) {
                    return 3;
                }

                if (instructorId.equals(s.getInstructorId())) {
                    return 2;
                }

                s.setInstructorId(instructorId);
                return 1;
            }
        }
        return -1;
    }

    /*
    1 => removed
    2 => student has no instructor
    -1 => id not found
     */
    public int removeInstructor(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                if (s.getInstructorId() == null) {
                    return 2;
                }

                s.setInstructorId(null);
                return 1;
            }
        }
        return -1;
    }

    public List<Student> getStudentsByInstructorId(String instructorId) {
        List<Student> studentsByInstructorId = new ArrayList<>();
        for (Student s : students) {
            if (instructorId.equals(s.getInstructorId())) {
                studentsByInstructorId.add(s);
            }
        }
        return studentsByInstructorId;
    }

    public List<Student> getStudentsByName(String name) {
        List<Student> studentsByName = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                studentsByName.add(s);
            }
        }
        return studentsByName;
    }
}
