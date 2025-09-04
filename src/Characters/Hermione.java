package Characters;
import Spells.*;
public class Hermione extends Character{
     //asignacion de hechizo al personaje
    public Hermione(){
        sp = new WingardiumLeviosa();
    }
    //saludo del personaje
public void display(){
        System.out.println("Hellow, My name is Hermione Granger, and this is my spell");
    }
}
