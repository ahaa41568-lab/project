public class Forward extends Player implements Scorable {
    private int goals; [span_3](start_span)

    public Forward(String name, int age, int number) {
        super(name, age, number); [span_4](start_span)
    }

    @Override
    public void showRole() {
        [span_5](start_span)System.out.println("Role: Forward - Main objective is scoring.");[span_5](end_span)
    }

    @Override
    public void scoreGoal() {
        goals++;
        [span_6](start_span)System.out.println(name + " scored! Total: " + goals);[span_6](end_span)
    }
}