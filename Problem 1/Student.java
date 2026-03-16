/**
 * Student.java
 * Student extends Person and adds an id number and GPA.
 */
public class Student extends Person {

    protected String myIdNum;  // Student Id Number
    protected double myGPA;    // grade point average

    /**
     * Constructor uses super() to build the Person parts.
     */
    public Student(String name, int age, String gender, String idNum, double gpa) {
        super(name, age, gender);
        this.myIdNum = idNum;
        this.myGPA = gpa;
    }

    // getters
    public String getIdNum() {
        return myIdNum;
    }

    public double getGPA() {
        return myGPA;
    }

    // setters
    public void setIdNum(String idNum) {
        myIdNum = idNum;
    }

    public void setGPA(double gpa) {
        myGPA = gpa;
    }

    @Override
    public String toString() {
        return super.toString() + ", id: " + myIdNum + ", gpa: " + myGPA;
    }
}
