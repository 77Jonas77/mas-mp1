import java.time.LocalDate;

public class Person extends PersonExtension{
    private String name;
    private String lastName;
    private LocalDate birthDate; // dla atr. pochodnego
    private Contact contact; // atr. złożony

    public Person(String name, String lastName, LocalDate birthDate, Contact contact) {
        try{
        setName(name);
        setLastName(lastName);
        setBirthDate(birthDate);
        setContact(contact);
        } catch (Exception e) {
            e.printStackTrace();
            removeFromExtent();
        }
    }

    public void setName(String name) {
        if(name == null || name.isBlank()) { // empty czy blank?
            throw new IllegalArgumentException("Name cannot be blank or empty");
        }
        this.name = name;
    }

    public void setLastName(String lastName) {
        if(lastName !=null && lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be blank or empty");
        }
        this.lastName = lastName;
    }

    public void setBirthDate(LocalDate birthDate) {
        if(birthDate.isAfter(LocalDate.now())) { // <= czy musze wiecej logiki biz => +do np imiona znaki?
            throw new IllegalArgumentException("Birth date cannot be in the future");
        }
        this.birthDate = birthDate;
    }

    // atrybut pochodny - metoda obliczająca wiek
    public int calculateAge() {
        return LocalDate.now().getYear() - birthDate.getYear();
    }

    // przeciazenie metody calculateAge - roznica lat od interesujaacej daty
    public int calculateAge(LocalDate date) {
        return Math.abs(date.getYear() - birthDate.getYear());
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Contact getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", birthDate=" + birthDate +
                ", contact=" + contact +
                '}';
    }
}
