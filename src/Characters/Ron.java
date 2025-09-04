package Characters;
import Spells.*;
public class Ron extends Character{
     //asignacion de hechizo al personaje
    public Ron(){
        sp = new Expelliarmus();
    }
    //saludo del personaje
public void display(){
        System.out.println("Hellow, My name is Ron Weasley, and this is my spell");
    }
}
