package liskov;

public class Tiburon extends AnimalMarino {
    @Override
    public void Comer() {
        System.out.println("El tiburon esta comiendo");
    }
    
    @Override
    public void Nadar(){
        System.out.println("El tiburon esta nadando.");
    }
    @Override
     public void Respirar(){
        System.out.println("El tiburon respira por las branquias.");
    }
}