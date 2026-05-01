public abstract class Player extends Person {
    protected int performance;

    public Player(String name, int age, int performance) {
        super(name, age);
        this.performance = performance;
    }

    public abstract void training(); [span_7](start_span)

    [span_8](start_span)public void displayStats() { 
        System.out.println("Stats -> Performance: " + performance);
    }
}