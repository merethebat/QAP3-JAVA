/**
 * Person.java
 * 
 */
public class Person {

    // instance variables
    protected String myName;     // name of the person
    protected int myAge;         // person's age
    protected String myGender;   // "M" for male, "F" for female (or any string)

    /**
     * Constructor
     */
    public Person(String name, int age, String gender) {
        this.myName = name;
        this.myAge = age;
        this.myGender = gender;
    }

    // getters
    public String getName() {
        return myName;
    }

    public int getAge() {
        return myAge;
    }

    public String getGender() {
        return myGender;
    }

    // setters
    public void setName(String name) {
        myName = name;
    }

    public void setAge(int age) {
        myAge = age;
    }

    public void setGender(String gender) {
        myGender = gender;
    }

    @Override
    public String toString() {
        return myName + ", age: " + myAge + ", gender: " + myGender;
    }
}
