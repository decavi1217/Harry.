package Characters;
import Spells.*;
//clase abstacta character de la que extienden todos los personajes
public abstract class Character {
    //se llama al hechizo para asignar a cada personaje 
    Spell sp;
    public Character() { }

    public abstract void display();
    //se verifica que el personaje tenga hechizo seleccionado y se castea el hechizo
    public void castSpell() {
        if (sp != null) {
            sp.cast();
        } else {
            System.out.println("No spell selected!");
        }
    }
    //funcion para cambiar el hechizo de un personaje por otro
    public void setSp(Spell spl) {
        sp = spl;
    }

}
