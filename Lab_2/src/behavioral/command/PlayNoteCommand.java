package behavioral.command;

public class PlayNoteCommand implements Command {
    private String note;
    public PlayNoteCommand(String note) { this.note = note; }

    public void execute() { System.out.println("Секвенсор відтворює: " + note); }
}
