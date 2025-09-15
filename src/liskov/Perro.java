package liskov;


public class Perro extends Animal {
    @Override
    public void Comer() {
        System.out.println("El perro esta comiendo.");
    }
    @Override
     public void Respirar(){
        System.out.println("El perro respira por los pulmones.");
    }
}