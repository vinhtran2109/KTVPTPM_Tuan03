import java.util.ArrayList;
import java.util.List;

interface Component {
    void display(String indent);
}

class FileLeaf implements Component {
    private String name;
    private String data;

    public FileLeaf(String name, String data) {
        this.name = name;
        this.data = data;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- File: " + name + " (size=" + data.length() + ")");
    }
}

class Folder implements Component {
    private String name;
    private List<Component> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(Component c) { children.add(c); }
    public void remove(Component c) { children.remove(c); }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+ Folder: " + name);
        for (Component c : children) {
            c.display(indent + "  ");
        }
    }
}

public class CompositeDemo {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder etc = new Folder("etc");
        Folder usr = new Folder("usr");
        Folder bin = new Folder("bin");

        FileLeaf f1 = new FileLeaf("readme.txt", "Hello world");
        FileLeaf f2 = new FileLeaf("config.yaml", "setting: true");
        FileLeaf f3 = new FileLeaf("app.exe", "\u0000\u0001");

        root.add(f1);
        root.add(etc);
        root.add(usr);

        etc.add(f2);
        usr.add(bin);
        bin.add(f3);

        root.display("");
    }
}
