package Characters;
import Spells.*;
public class HarryPotter extends Character{
    //asignacion de hechizo al personaje
    public HarryPotter(){
        sp = new ExpectoPatronum();
    }
    //saludo del personaje
public void display(){
        System.out.println("Hellow, My name is Harry Potter, and this is my spell");
    }
}
