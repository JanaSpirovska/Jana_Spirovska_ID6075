import java.util.ArrayList;
import java.util.List;

public class StateSummary {
    public boolean[] checkboxes = new boolean[3];
    public String radioSelected;
    public String comboSelected;
    public List<String> listSelection = new ArrayList<>();

    @Override
    public String toString() {
        return "StateSummary{" +
                "checkboxes = " + (checkboxes[0] ? "Option 1 " : "") +
                (checkboxes[1] ? "Option 2 " : "") +
                (checkboxes[2] ? "Option 3 " : "") +
                ", radioSelected = '" + radioSelected + '\'' +
                ", comboSelected = '" + comboSelected + '\'' +
                ", listSelection = " + listSelection +
                '}';
    }
}

