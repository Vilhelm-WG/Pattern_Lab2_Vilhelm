package behavioral.mediator;

public abstract class Musician {
    protected Conductor conductor;
    public Musician(Conductor conductor) { this.conductor = conductor; }
}
