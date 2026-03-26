package behavioral.visitor;

public class MidiExportVisitor implements Visitor {
    public void visit(NoteElement note) {
        System.out.println("Експорт ноти " + note.name + " у формат MIDI...");
    }
    public void visit(ChordElement chord) {
        System.out.println("Експорт акорду " + chord.chordType + " у формат MIDI (розбиваємо на події)...");
    }
}
