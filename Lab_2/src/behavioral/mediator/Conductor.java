package behavioral.mediator;

public interface Conductor {
    void notify(Musician sender, String event);
}