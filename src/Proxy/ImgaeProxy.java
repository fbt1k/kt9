package Proxy;

public class ImgaeProxy implements Image{
    private RealImage image;
    private String filename;

    public ImgaeProxy(String filename){
        this.filename = filename;
    }

    @Override 
    public void Display() {
        if(image == null){
            image = new RealImage(filename);
        }
        image.Display();
    }
    
}
