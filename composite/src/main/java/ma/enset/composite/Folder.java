package ma.enset.composite;

import java.util.ArrayList;
import java.util.List;

public class Folder extends Component {
    private List<Component> components = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    public void addComponent(Component component) {
        components.add(component);
    }

    public void removeComponent(Component component) {
        components.remove(component);
    }

    public List<Component> getComponents() {
        return components;
    }

    @Override
    public void print(String indentation) {
        System.out.println(indentation + "+ Dossier : " + name + " (" + getSize() + " Ko)");
        for (Component component : components) {
            component.print(indentation + "    ");
        }
    }

    @Override
    public int getSize() {
        int total = 0;
        for (Component component : components) {
            total += component.getSize();
        }
        return total;
    }
}