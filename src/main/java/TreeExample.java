import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TreeExample {

    public static void main(String[] args) {
        Structure structure = new Structure("root");

        Structure dep1 = new Structure("dep1");
        Structure dep2 = new Structure("dep2");
        Structure dep3 = new Structure("dep3");

        Structure group11 = new Structure("group11");
        Structure group12 = new Structure("group12");

        Structure group21 = new Structure("group21");
        Structure group22 = new Structure("group22");

        Structure group31 = new Structure("group31");
        Structure group32 = new Structure("group32");

        structure.setChildren(new ArrayList<>(Arrays.asList(dep1, dep2, dep3)));
        dep1.setChildren(new ArrayList<>(Arrays.asList(group11, group12)));
        dep2.setChildren(new ArrayList<>(Arrays.asList(group21, group22)));
        dep3.setChildren(new ArrayList<>(Arrays.asList(group31, group32)));

        System.out.println(structure.find(group11, structure));
    }



}
