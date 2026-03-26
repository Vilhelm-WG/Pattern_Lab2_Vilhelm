package behavioral.iterator;

public class StandardIterator implements NoteIterator {
    private SheetMusicCollection collection;
    private int index = 0;

    public StandardIterator(SheetMusicCollection collection) {
        this.collection = collection;
    }

    @Override
    public boolean hasNext() {
        return index < collection.getNotes().size();
    }

    @Override
    public String nextNote() {
        return collection.getNotes().get(index++);
    }
}