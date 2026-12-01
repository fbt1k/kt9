package Composite;

public class File implements FileSysCom{
    private String name;
    private int size;

    public File(String name, int size){
        this.name = name;
        this.size = size;
    }
    
    @Override 
    public int getSize() {
        return size;
    }
    
}
