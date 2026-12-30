package sn.isep.billetterie;

import java.util.List;

public class PlusLongueFile {

    public int trouver(List<Integer> files) {
        if (files.isEmpty()) {
            throw new IllegalArgumentException("Aucune file");
        }
        int plusLongue = files.get(0);
        for (int file : files) {
            if (file > plusLongue) {
                plusLongue = file;
            }
        }
        return plusLongue;
    }
}
