package behavioral.memento;

public class SheetMemento {
    private final String notes;
    public SheetMemento(String notes) { this.notes = notes; }
    public String getNotes() { return notes; }
}
