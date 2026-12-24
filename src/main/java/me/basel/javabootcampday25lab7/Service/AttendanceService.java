package me.basel.javabootcampday25lab7.Service;

import me.basel.javabootcampday25lab7.Model.Attendance;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceService {

    private final List<Attendance> attendances = new ArrayList<>();

    public List<Attendance> getAllAttendances() {
        return attendances;
    }

    public boolean addAttendance(Attendance attendance) {
        for (Attendance a : attendances) {
            if (a.getAttendanceId().equals(attendance.getAttendanceId())) {
                return false;   // to prevent duplicate IDs
            }
        }

        attendances.add(attendance);
        return true;
    }

    public boolean updateAttendance(String id, Attendance attendance) {
        for (int i = 0; i < attendances.size(); i++) {
            if (attendances.get(i).getAttendanceId().equals(id)) {
                attendance.setAttendanceId(id);  // just to make sure the ID of the updated attendance matches the old attendance
                attendances.set(i, attendance);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAttendance(String id) {
        for (Attendance a : attendances) {
            if (a.getAttendanceId().equals(id)) {
                attendances.remove(a);
                return true;
            }
        }
        return false;
    }

    public List<Attendance> getAbsencesByStudentId(String studentId) {
        List<Attendance> absencesByStudentId = new ArrayList<>();
        for (Attendance a : attendances) {
            if (a.getStudentId().equals(studentId) && a.isAbsent()) {
                absencesByStudentId.add(a);
            }
        }
        return absencesByStudentId;
    }

    public List<Attendance> getAttendancesByDate(LocalDate date) {
        List<Attendance> attendancesByDate = new ArrayList<>();
        for (Attendance a : attendances) {
            if (a.getDate().equals(date)) {
                attendancesByDate.add(a);
            }
        }
        return attendancesByDate;
    }

    /*
    1 => marked as absent
    2 => already absent
    -1 => id not found
     */
    public int markAbsent(String id) {
        for (Attendance a : attendances) {
            if (a.getAttendanceId().equals(id)) {
                if (a.isAbsent()) {
                    return 2;
                }

                a.setAbsent(true);
                return 1;
            }
        }
        return -1;
    }

    // returns -1 if the student has no attendance records
    public double getAbsencePercentage(String studentId) {
        int total = 0;
        int absences = 0;
        for (Attendance a : attendances) {
            if (a.getStudentId().equals(studentId)) {
                total++;
                if (a.isAbsent()) {
                    absences++;
                }
            }
        }

        if (total == 0) {
            return -1;
        }
        return absences * 100.0 / total;
    }
}
