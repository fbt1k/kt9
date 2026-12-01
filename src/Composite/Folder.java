package Composite;
import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSysCom {
    private String name;

    private List <FileSysCom> children = new ArrayList<>();
    
    public Folder(String name){
        this.name = name;
    }

    public void add(FileSysCom component){
        children.add(component);
    }

    @Override 
    public int getSize() {
        int total = 0;
        for (FileSysCom component : children){
            total += component.getSize();
        }
        return total;
    }
}
