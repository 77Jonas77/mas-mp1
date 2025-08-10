import java.io.Serializable;

public class Experiment implements Serializable {
    private int id;
    private String title;
    private String description;
    private String result; //atr. opcjonalny

    private static int nextId = 1;

    public Experiment(String title, String description, String result) {
        setTitle(title);
        setDescription(description);
        setResult(result);
        setId(nextId++);
    }

    public Experiment(String title, String description) {
        setTitle(title);
        setDescription(description);
        setId(nextId++);
    }

    public void setId(int id) {
        if(id < 0) { // czy to jest konieczne jesli my sie opiekujemy nextId?
            throw new IllegalArgumentException("Id cannot be negative");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank or empty");
        }
        this.title = title;
    }

    public void setDescription(String description) {
        if(description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be blank or empty");
        }
        this.description = description;
    }

    public void setResult(String result) { // ?
        if(result != null && !result.isBlank()){
            this.result = result;
        }
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getResult() {
        return result;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Experiment{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}
