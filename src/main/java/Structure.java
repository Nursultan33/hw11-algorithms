import java.util.ArrayList;
import java.util.List;

public class Structure implements SearchTree {
    private String name;
    private List<Structure> children = new ArrayList<>();

    public String getName() {
        return name;
    }

    public List<Structure> getChildren() {
        return children;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChildren(List<Structure> children) {
        this.children = children;
    }

    public Structure(String name) {
        this.name = name;
    }

    @Override
    public String find(Structure T, Structure item) {
        if (item.equals(T)) {
            return T.getName();

        }
        for (Structure child : item.getChildren()) {
            String result =  find(T, child);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
