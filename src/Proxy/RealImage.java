package Proxy;

public class RealImage implements Image{
    private String filename;

    public RealImage(String filename){
        this.filename = filename;

        load();
    }

    private void load(){
        System.out.println("загружаем " + filename);
    }

    @Override 
    public void Display() {
        System.out.println("отображаем " + filename);
    }

    
}
