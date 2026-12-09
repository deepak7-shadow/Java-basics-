import java.lang.reflect.*;

class Student {
    String name;
    int age;

    public void display() {
        System.out.println("Student details");
    }
}

class Main {
    public static void main(String[] args) {

        Class<?> cls = Student.class;

        System.out.println("Class Name: " + cls.getName());

        System.out.println("\nFields:");
        Field[] fields = cls.getDeclaredFields();

        for (Field field : fields) {
            System.out.println(field.getName());
        }

        System.out.println("\nMethods:");
        Method[] methods = cls.getDeclaredMethods();

        for (Method method : methods) {
            System.out.println(method.getName());
        }

        System.out.println("\nConstructors:");
        Constructor<?>[] constructors = cls.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor.getName());
        }
    }
}
