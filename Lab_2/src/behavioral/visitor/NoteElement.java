package behavioral.visitor;

public class NoteElement implements MusicalElement {
    public String name;
    public NoteElement(String name) { this.name = name; }
    public void accept(Visitor visitor) { visitor.visit(this); }
}
