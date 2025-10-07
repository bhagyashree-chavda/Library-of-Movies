public class Actor {
    private  String name;
    public Actor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // So we can print actor names easily
    @Override
    public String toString() {
        return name;
    }
}
