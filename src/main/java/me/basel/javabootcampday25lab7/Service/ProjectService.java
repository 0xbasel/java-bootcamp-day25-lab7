package me.basel.javabootcampday25lab7.Service;

import me.basel.javabootcampday25lab7.Model.Project;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();

    public List<Project> getAllProjects() {
        return projects;
    }

    public boolean addProject(Project project) {
        for (Project p : projects) {
            if (p.getId().equals(project.getId())) {
                return false;   // to prevent duplicate IDs
            }
        }

        project.setSubmitted(false);    // just in case the user entered something else
        projects.add(project);
        return true;
    }

    public boolean updateProject(String id, Project project) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                project.setId(id);  // just to make sure the ID of the updated project matches the old project
                project.setSubmitted(projects.get(i).isSubmitted());  // only changed by submit
                projects.set(i, project);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProject(String id) {
        for (Project p : projects) {
            if (p.getId().equals(id)) {
                projects.remove(p);
                return true;
            }
        }
        return false;
    }

    /*
    1 => submitted
    2 => already submitted
    3 => deadline has passed
    -1 => id not found
     */
    public int submitProject(String id) {
        for (Project p : projects) {
            if (p.getId().equals(id)) {
                if (p.isSubmitted()) {
                    return 2;
                }

                if (LocalDate.now().isAfter(p.getDeadline())) {
                    return 3;
                }

                p.setSubmitted(true);
                return 1;
            }
        }
        return -1;
    }

    public List<Project> getProjectsByStudentId(String studentId) {
        List<Project> projectsByStudentId = new ArrayList<>();
        for (Project p : projects) {
            if (p.getStudentId().equals(studentId)) {
                projectsByStudentId.add(p);
            }
        }
        return projectsByStudentId;
    }

    public List<Project> getOverdueProjects() {
        List<Project> overdueProjects = new ArrayList<>();
        for (Project p : projects) {
            if (!p.isSubmitted() && LocalDate.now().isAfter(p.getDeadline())) {
                overdueProjects.add(p);
            }
        }
        return overdueProjects;
    }

    /*
    1 => extended
    2 => already submitted
    3 => new deadline is not after the current deadline
    -1 => id not found
     */
    public int extendDeadline(String id, LocalDate deadline) {
        for (Project p : projects) {
            if (p.getId().equals(id)) {
                if (p.isSubmitted()) {
                    return 2;
                }

                if (!deadline.isAfter(p.getDeadline())) {
                    return 3;
                }

                p.setDeadline(deadline);
                return 1;
            }
        }
        return -1;
    }
}
