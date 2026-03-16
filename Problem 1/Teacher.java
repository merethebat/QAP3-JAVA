/**
 * Teacher.java
 * Teacher extends Person and adds subject and salary.
 */
public class Teacher extends Person {

    private String mySubject;  // like "Computer Science", "English", etc.
    private double mySalary;   // annual salary

    /**
     * Constructor
     */
    public Teacher(String name, int age, String gender, String subject, double salary) {
        super(name, age, gender);
        this.mySubject = subject;
        this.mySalary = salary;
    }

    // getters
    public String getSubject() {
        return mySubject;
    }

    public double getSalary() {
        return mySalary;
    }

    // setters
    public void setSubject(String subject) {
        mySubject = subject;
    }

    public void setSalary(double salary) {
        mySalary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + ", subject: " + mySubject + ", salary: " + mySalary;
    }
}
