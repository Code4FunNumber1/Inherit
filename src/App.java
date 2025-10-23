public class App {
    public static void main(String[] args) {
        Person person = new Person();
        Person teacher = new Teacher();
        Person student = new Student();

        person.introduce();
        teacher.introduce();
        student.introduce();
    }
}
