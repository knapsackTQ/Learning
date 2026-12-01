// Create Attendance interface with markAttendance() and displayAttendance(). 
// Implement it in FullTimeEmployee (count days) and PartTimeEmployee (add four hours per attendance). 
// Use interface references.

package Homework.Day4;
public class EmployeeAttendanceSystem {
    public static void main(String[] args) {
        Attendance fullTimeEmployee = new FullTimeEmployee();
        Attendance partTimeEmployee = new PartTimeEmployee();

        fullTimeEmployee.markAttendance();
        fullTimeEmployee.markAttendance();
        partTimeEmployee.markAttendance();

        fullTimeEmployee.displayAttendance();
        partTimeEmployee.displayAttendance();
    }
}

interface Attendance {
    void markAttendance();

    void displayAttendance();
}

class FullTimeEmployee implements Attendance {
    private int daysPresent;

    @Override
    public void markAttendance() {
        daysPresent++;
    }

    @Override
    public void displayAttendance() {
        System.out.println("Full-time attendance: " + daysPresent + " days");
    }
}

class PartTimeEmployee implements Attendance {
    private int hoursWorked;

    @Override
    public void markAttendance() {
        hoursWorked += 4;
    }

    @Override
    public void displayAttendance() {
        System.out.println("Part-time attendance: " + hoursWorked + " hours");
    }
}
