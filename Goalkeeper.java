public class Goalkeeper extends Player {
    private int saves; 

    public Goalkeeper(String name, int age, int number) {
        super(name, age, number);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Goalkeeper - Defending the net.");
    }

    public void displayStats() {
        super.showRole(); [span_8](start_span)
        System.out.println("Total Saves: " + saves);
    }
}