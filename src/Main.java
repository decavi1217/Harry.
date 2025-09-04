import Characters.*;
import Characters.Character;
import Spells.*;
//main
public class Main {
    public static void main (String[] args){
        //personaje harry potter implementando su hechizo
        Character harry =new HarryPotter();
        harry.display();
        harry.castSpell();
        System.out.println();
        //personaje hermione implementando su hechizo   
        Character hermione =new Hermione();
        hermione.display();
        hermione.castSpell();
        System.out.println();
        //personaje ron implementando su hechizo
        Character ron =new Ron();
        ron.display();
        ron.castSpell();
        System.out.println();

         // cambiando el hechizo principal de hermione
        System.out.println(">>> Changing the way of the Hermione cast a spell");
        hermione.setSp(new OculusReparo());
        hermione.display();
        hermione.castSpell();
        System.out.println();
    }
}
