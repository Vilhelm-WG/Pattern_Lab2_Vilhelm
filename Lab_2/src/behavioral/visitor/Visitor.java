package behavioral.visitor;

public interface Visitor {
    void visit(NoteElement note);
    void visit(ChordElement chord);
}
