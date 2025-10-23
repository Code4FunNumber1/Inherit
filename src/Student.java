public class Student extends Person {

    protected String gradeLevel;

    @Override
    public void introduce() {
        System.out.println("Smart Idiot\n" + name + "\n" + age + "\n" + gradeLevel + "\n");
    }
}
