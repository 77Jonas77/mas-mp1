import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LabTechnician extends Person {
    private List<Experiment> experiments = new ArrayList<>(); //atr. powtarzalny
    private String specialization;

    private static String labName = "Main Lab"; //atr. klasowy

    public LabTechnician(String name, String lastName, LocalDate birthDate, Contact contact, String specialization) {
        super(name, lastName, birthDate, contact);
        try {
            setSpecialization(specialization);
        } catch (Exception e) {
            e.printStackTrace();
            removeFromExtent();
        }
    }

    //metoda klasowa
    public static List<LabTechnician> findBySpecialization(String specialization) {
        return PersonExtension.getExtentFromClass(LabTechnician.class).stream()
                .filter(lt -> lt.getSpecialization().equalsIgnoreCase(specialization))
                .toList();
    }

//    public void setExperiments(List<Experiment> experiments) {
//        this.experiments = experiments;
//    }

    //czy tutaj ma byc remove np byId czy mozna zostawic takie domyslne
    public void addExperiment(Experiment experiment) {
        experiments.add(experiment);
    }

    //czy po id moze byc czy trzeba po czyms innym?
    public void removeExperimentById(int experimentId) {
        if (experiments.removeIf(experiment -> experiment.getId() == experimentId)) {
            System.out.println("Experiment with id: " + experimentId + " removed");
        } else {
            System.out.println("Experiment with id: " + experimentId + " not found");
        }
    }

    public void addResultToExperiment(int experimentId, String result) {
        experiments.stream()
                .filter(experiment -> experiment.getId() == experimentId)
                .findFirst()
                .ifPresent(experiment -> experiment.setResult(result));
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty");
        }
        this.specialization = specialization;
    }

    public static void setLabName(String labName) {
        if (labName == null || labName.isEmpty()) {
            throw new IllegalArgumentException("Lab name cannot be empty");
        }
        LabTechnician.labName = labName;
    }

    public List<Experiment> getExperiments() {
        return Collections.unmodifiableList(experiments);
    }

    public String getSpecialization() {
        return specialization;
    }

    public static String getLabName() {
        return labName;
    }

    //przesloniecie metody z klasy Person
    @Override
    public String toString() {
        return "LabTechnician{" +
                "experiments=" + experiments +
                ", specialization='" + specialization + '\'' +
                " " +super.toString() + '}';
    }
}
