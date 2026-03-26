package behavioral.visitor;

public class ChordElement implements MusicalElement {
    public String chordType;
    public ChordElement(String chordType) { this.chordType = chordType; }
    public void accept(Visitor visitor) { visitor.visit(this); }
}