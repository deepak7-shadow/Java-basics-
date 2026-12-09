import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Course {
    String name();
    int duration();
}

@Course(name = "Java Programming", duration = 30)
class Student {
}

class Main {
    public static void main(String[] args) {

        Class<Student> cls = Student.class;

        Course course = cls.getAnnotation(Course.class);

        System.out.println("Course Name: " + course.name());
        System.out.println("Duration: " + course.duration() + " days");
    }
}
