public abstract class Person {
    protected String name; [span_2](start_span)//[span_2](end_span)
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void showRole(); [span_3](start_span)

    @Override
    [span_4](start_span)public String toString() { 
        return "Name: " + name + " | Age: " + age;
    }
}