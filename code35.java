class Student {

    String name;
    int age;

    Student() {
        System.out.println("Default Constructor");
    }

    Student(String name) {
        this.name = name;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
class code35
{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Varsha");
        Student s3 = new Student("Varsha", 20);
    }
}
