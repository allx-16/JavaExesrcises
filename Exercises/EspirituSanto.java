package Exercises;

public class EspirituSanto extends Hijo {
    String apellidoReal;
    public EspirituSanto(String nombre, String apellido, String apellidoReal){
        super(nombre, apellido);
        this.apellidoReal = apellidoReal;
    }
    public boolean pruebaPaternidad(){
        // equals compara el contenido de las cadenas, no la referencia
        return this.apellido.equals(this.apellidoReal);
    }
}
