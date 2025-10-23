public class Teacher extends Person {

    protected String subject;

    @Override
    public void introduce() {
        System.out.println("I Hate My Life!!!\n" + name + "\n" + age + "\n" + subject + "\n");
    }
}
