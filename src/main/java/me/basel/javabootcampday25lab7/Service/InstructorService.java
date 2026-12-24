package me.basel.javabootcampday25lab7.Service;

import me.basel.javabootcampday25lab7.Model.Instructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService {

    private final List<Instructor> instructors = new ArrayList<>();

    public List<Instructor> getAllInstructors() {
        return instructors;
    }

    public boolean addInstructor(Instructor instructor) {
        for (Instructor i : instructors) {
            if (i.getId().equals(instructor.getId())) {
                return false;   // to prevent duplicate IDs
            }
        }

        instructors.add(instructor);
        return true;
    }

    public boolean updateInstructor(String id, Instructor instructor) {
        for (int i = 0; i < instructors.size(); i++) {
            if (instructors.get(i).getId().equals(id)) {
                instructor.setId(id);  // just to make sure the ID of the updated instructor matches the old instructor
                instructors.set(i, instructor);
                return true;
            }
        }
        return false;
    }

    public boolean deleteInstructor(String id) {
        for (Instructor i : instructors) {
            if (i.getId().equals(id)) {
                instructors.remove(i);
                return true;
            }
        }
        return false;
    }

    public Instructor getInstructorById(String id) {
        for (Instructor i : instructors) {
            if (i.getId().equals(id)) {
                return i;
            }
        }
        return null;
    }

    public List<Instructor> getInstructorsBySpecialty(String specialty) {
        List<Instructor> instructorsBySpecialty = new ArrayList<>();
        for (Instructor i : instructors) {
            if (i.getSpecialty().equalsIgnoreCase(specialty)) {
                instructorsBySpecialty.add(i);
            }
        }
        return instructorsBySpecialty;
    }

    public List<Instructor> getInstructorsByName(String name) {
        List<Instructor> instructorsByName = new ArrayList<>();
        for (Instructor i : instructors) {
            if (i.getName().equalsIgnoreCase(name)) {
                instructorsByName.add(i);
            }
        }
        return instructorsByName;
    }

    /*
    1 => changed
    2 => instructor already has that specialty
    -1 => id not found
     */
    public int changeSpecialty(String id, String specialty) {
        for (Instructor i : instructors) {
            if (i.getId().equals(id)) {
                if (i.getSpecialty().equalsIgnoreCase(specialty)) {
                    return 2;
                }

                i.setSpecialty(specialty);
                return 1;
            }
        }
        return -1;
    }
}
