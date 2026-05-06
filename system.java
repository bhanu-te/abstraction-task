
abstract class User {
    String username;
    String email;
    String role;

    
    User(String username, String email, String role) {
        this.username = username;
        this.email = email;
        this.role = role;
    }

    abstract void accessDashboard();

    void login() {
        System.out.println("Login successful.");
    }

    void logout() {
        System.out.println("Logout successful.");
    }

    void updateProfile() {
        System.out.println("Profile updated successfully.");
    }
}

class Student extends User {
    String[] enrolledCourses;
    int[] grades;

    Student(String username, String email, String[] enrolledCourses, int[] grades) {
        super(username, email, "Student");
        this.enrolledCourses = enrolledCourses;
        this.grades = grades;
    }

    @Override
    void accessDashboard() {
        System.out.print("Accessing student dashboard: Enrolled Courses: ");
        for (String course : enrolledCourses) {
            System.out.print(course + " ");
        }
        System.out.print("; Grades: ");
        for (int grade : grades) {
            System.out.print(grade + " ");
        }
        System.out.println();
    }
}

class Instructor extends User {
    String[] createdCourses;
    java.util.Map<String, String[]> studentSubmissions;

    Instructor(String username, String email, String[] createdCourses, java.util.Map<String, String[]> studentSubmissions) {
        super(username, email, "Instructor");
        this.createdCourses = createdCourses;
        this.studentSubmissions = studentSubmissions;
    }

    @Override
    void accessDashboard() {
        System.out.print("Accessing instructor dashboard: Created Courses: ");
        for (String course : createdCourses) {
            System.out.print(course + " ");
        }
        System.out.println("; Student Submissions: ");
        for (String course : studentSubmissions.keySet()) {
            System.out.print(course + " - ");
            for (String submission : studentSubmissions.get(course)) {
                System.out.print(submission + " ");
            }
            System.out.println();
        }
    }
}


class Admin extends User {
    java.util.Map<String, Integer> siteAnalytics;
    String[] userManagementTools;

    Admin(String username, String email, java.util.Map<String, Integer> siteAnalytics, String[] userManagementTools) {
        super(username, email, "Admin");
        this.siteAnalytics = siteAnalytics;
        this.userManagementTools = userManagementTools;
    }

    @Override
    void accessDashboard() {
        System.out.print("Accessing admin dashboard: Site Analytics - ");
        for (String key : siteAnalytics.keySet()) {
            System.out.print(key + ": " + siteAnalytics.get(key) + " ");
        }
        System.out.print("; User Management Tools: ");
        for (String tool : userManagementTools) {
            System.out.print(tool + " ");
        }
        System.out.println();
    }
}


public class System {
    public static void main(String[] args) {
        
        String[] courses = {"Math", "Science"};
        int[] grades = {90, 85};
        User student = new Student("student1", "student1@example.com", courses, grades);
        student.login();
        student.accessDashboard();
        student.updateProfile();
        student.logout();

        String[] createdCourses = {"Math 101"};
        java.util.Map<String, String[]> submissions = new java.util.HashMap<>();
        submissions.put("Math 101", new String[]{"Submission 1", "Submission 2"});
        User instructor = new Instructor("instructor1", "instructor1@example.com", createdCourses, submissions);
        instructor.login();
        instructor.accessDashboard();
        instructor.updateProfile();
        instructor.logout();

        java.util.Map<String, Integer> analytics = new java.util.HashMap<>();
        analytics.put("Visitors", 1000);
        analytics.put("Courses", 50);
        String[] tools = {"Add User", "Remove User"};
        User admin = new Admin("admin1", "admin1@example.com", analytics, tools);
        admin.login();
        admin.accessDashboard();
        admin.updateProfile();
        admin.logout();
    }
}
