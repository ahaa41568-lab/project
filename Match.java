public class Match {
    public void simulate(Player[] players) {
        System.out.println("--- Match Simulation Started ---");
        for (Player p : players) {
            p.showRole(); [span_14](start_span)
            p.training();
        }
    }
}