package ma.enset.composite;

public class File extends Component {
    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public void print(String indentation) {
        System.out.println(indentation + "- Fichier : " + name + " (" + size + " Ko)");
    }

    @Override
    public int getSize() {
        return size;
    }
}