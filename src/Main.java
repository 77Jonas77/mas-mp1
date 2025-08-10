import java.io.IOException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Niepoprawne stworzenie lab technician
        LabTechnician labTechnicianExceptions = new LabTechnician("", "errorrrr", LocalDate.of(2010, 1, 12), new Contact("err@doe.pl", "+48123456789"), "Chemistry");
        System.out.println(PersonExtension.getExtentFromClass(LabTechnician.class));

        // Poprawne stworzenie lab technician
        LabTechnician labTechnician1 = new LabTechnician("John", "Doe", LocalDate.of(2004, 1, 13), new Contact("john@doe.pl", "+48123456789"), "Physics");
        LabTechnician labTechnician2 = new LabTechnician("Pika", "Pika", LocalDate.of(2002, 12, 16), new Contact("pika@pika.pl", "+48123456123"), "Lighting");
        LabTechnician labTechnician3 = new LabTechnician("Anakin", "Skywalker", LocalDate.of(2000, 1, 15), new Contact("an@ky.pl", "+48321456789"), "Betraying Friends");
        System.out.println("Lab technicians extent:");
        System.out.println(PersonExtension.getExtentFromClass(LabTechnician.class));

        // Dodawanie eksperymentów + atrybut opcjonalny wynikajacy z tego
        labTechnician1.addExperiment(new Experiment("Experiment 1", "Description 1"));
        System.out.println(labTechnician1);

        // Usuwanie eksperymentów
        labTechnician1.removeExperimentById(1);
        System.out.println(labTechnician1);

        //Dodawanie rezultatów do eksperymentów
        labTechnician2.addExperiment(new Experiment("Experiment 2", "Description 2"));
        System.out.println(labTechnician2);
        labTechnician2.addResultToExperiment(2, "Result HERE");
        System.out.println(labTechnician2.getExperiments());

        // brak dost do edycji listy eksperymentów
        // labTechnician2.getExperiments().add(new Experiment("Experiment 3", "Description 3"));

        // Atrybut klasowy
        System.out.println("Lab name: " + LabTechnician.getLabName());

        //Atrybut pochodny
        System.out.println("Age of lab technician 1: " + labTechnician1.calculateAge());

        //przeciazenie
        System.out.println("Age from specific date: " + labTechnician1.calculateAge(LocalDate.of(2020, 1, 1)));

        // metoda klasowa
        System.out.println("Lab technicians with specialization Physics: " + LabTechnician.findBySpecialization("Physics"));

        //Zapis i odczyt
//        try {
//            PersonExtension.saveExtent();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

//        try {
//            PersonExtension.loadExtent();
//        } catch (IOException | ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//
//        System.out.println("Lab technicians extent after loading:" + PersonExtension.getExtentFromClass(LabTechnician.class));
//        System.out.println("Lab name after loading: " + LabTechnician.getLabName());
    }
}