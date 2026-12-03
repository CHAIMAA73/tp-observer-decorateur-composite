package ma.enset.composite;

public abstract class Component {
    protected String name;

    public Component(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void print(String indentation);

    public abstract int getSize();
}