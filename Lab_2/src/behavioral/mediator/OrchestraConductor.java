package behavioral.mediator;

public class OrchestraConductor implements Conductor {
    private Violinist violinist;
    private Pianist pianist;

    public void setMusicians(Violinist violinist, Pianist pianist) {
        this.violinist = violinist;
        this.pianist = pianist;
    }

    @Override
    public void notify(Musician sender, String event) {
        if (event.equals("вступ_готовий")) {
            System.out.println("[Диригент змахує паличкою]");
            pianist.playAccompaniment();
            violinist.playMainTheme();
        }
    }
}
