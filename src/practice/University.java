package practice;

public class University {

    private Course[] courses;  
    private int count = 0;      

    University() {
        System.out.println("University created");
    }

  
    private void initCourses() {
        if (courses == null) {
            courses = new Course[4];   
        }
    }

    public void addCourse(String name) {
        initCourses();

        if (count < courses.length) {
            courses[count] = new Course(name);
            count++;
        } else {
            System.out.println("Course limit reached");
        }
    }

    public void showCourses() {
        initCourses();

        System.out.println("Courses offered:");
        for (int i = 0; i < count; i++) {
            System.out.println(courses[i].name);
        }
    }

    public static void main(String[] args) {

        University uni = new University();
//
//        uni.addCourse("Hindi");
//        uni.addCourse("Java");
//        uni.addCourse("Math");
//        uni.addCourse("Physics");

        uni.showCourses();
    }
}
