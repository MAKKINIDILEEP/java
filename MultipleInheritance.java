// Class with object, methods for personal and qualification details
public class PersonDetails {

    String name;
    int age;
    String city;
    String degree;
    String college;
    int year;

    // Constructor
    PersonDetails(String name, int age, String city,
                  String degree, String college, int year) {
        this.name    = name;
        this.age     = age;
        this.city    = city;
        this.degree  = degree;
        this.college = college;
        this.year    = year;
    }

    void personalDetails() {
        System.out.println("--- Personal Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age:  " + age);
        System.out.println("City: " + city);
    }

    void qualificationDetails() {
        System.out.println("--- Qualification Details ---");
        System.out.println("Degree:  " + degree);
        System.out.println("College: " + college);
        System.out.println("Year:    " + year);
    }

    public static void main(String[] args) {
        PersonDetails p = new PersonDetails(
            "Karthik", 21, "Visakhapatnam",
            "B.Tech AI&ML", "Aditya University", 2026
        );
        p.personalDetails();
        p.qualificationDetails();
    }
}