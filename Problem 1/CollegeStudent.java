/**
 * CollegeStudent.java
 * CollegeStudent extends Student and adds year and major.
 */
public class CollegeStudent extends Student {

    private int myYear;      // current level in college (1=frosh, 2=soph, etc.)
    private String myMajor;  // like "Electrical Engineering", "Communications", etc.

    /**
     * Constructor
     */
    public CollegeStudent(String name, int age, String gender,
                          String idNum, double gpa,
                          int year, String major) {
        super(name, age, gender, idNum, gpa);
        this.myYear = year;
        this.myMajor = major;
    }

    // getters
    public int getYear() {
        return myYear;
    }

    public String getMajor() {
        return myMajor;
    }

    // setters
    public void setYear(int year) {
        myYear = year;
    }

    public void setMajor(String major) {
        myMajor = major;
    }

    @Override
    public String toString() {
        return super.toString() + ", year: " + myYear + ", major: " + myMajor;
    }
}
