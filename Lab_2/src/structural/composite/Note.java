package structural.composite;

// Окрема нота (Листок)
public class Note implements Playable {
    private String name;

    public Note(String name) {
        this.name = name;
    }

    @Override
    public void play() {
        System.out.println("Грає нота: " + name);
    }
}