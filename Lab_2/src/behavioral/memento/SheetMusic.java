package behavioral.memento;

public class SheetMusic {
    private String notes = "";

    public void addNote(String note) { this.notes += note + " "; }
    public void show() { System.out.println("Поточна партитура: " + notes); }

    public SheetMemento save() { return new SheetMemento(notes); }
    public void restore(SheetMemento memento) { this.notes = memento.getNotes(); }
}
