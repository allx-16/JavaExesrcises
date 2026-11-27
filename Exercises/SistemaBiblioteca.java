package Exercises;

/**
 * Integración de los cuatro pilares: Libro (encapsulamiento), Usuario
 * (abstracción), UsuarioRegular / UsuarioPremium (herencia) y
 * getMaximoPrestamos() con reglas distintas por tipo (polimorfismo).
 */
public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Libro[] libros = {
            new Libro("Cien años de soledad"),
            new Libro("El principito"),
            new Libro("Rayuela")
        };
        for (Libro libro : libros) {
            biblioteca.agregarLibro(libro);
        }

        Usuario[] usuarios = { new UsuarioRegular("Ana"), new UsuarioPremium("Luis") };
        for (Usuario usuario : usuarios) {
            System.out.println(usuario.getNombre() + " puede pedir hasta "
                    + usuario.getMaximoPrestamos() + " libros");
        }

        Usuario ana = usuarios[0];
        biblioteca.prestarLibro(libros[0], ana);
        biblioteca.prestarLibro(libros[1], ana);
        try {
            biblioteca.prestarLibro(libros[2], ana);
        } catch (IllegalStateException e) {
            System.out.println("Ana: " + e.getMessage());
        }

        biblioteca.devolverLibro(libros[0], ana);
        biblioteca.prestarLibro(libros[2], ana);
        System.out.println("Ana tiene " + biblioteca.prestamosDe(ana) + " libros prestados");
    }
}
