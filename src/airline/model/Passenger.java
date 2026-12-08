
package airline.model;

public class Passenger {

    private String fullName;
    private int age;
    private String contactNumber;

    public Passenger(String fullName, int age, String contactNumber) {
        this.fullName = fullName;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void displayInfo() {

        System.out.println("\n===== PASSENGER INFORMATION =====");
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Contact Number: " + contactNumber);
    }
}
