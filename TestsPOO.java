import java.util.Arrays;
import java.util.List;

import Exercises.Automovil;
import Exercises.Biblioteca;
import Exercises.Circulo;
import Exercises.CuentaBancaria;
import Exercises.Figura;
import Exercises.Libro;
import Exercises.Motocicleta;
import Exercises.Notificacion;
import Exercises.NotificacionConsola;
import Exercises.NotificacionCorreo;
import Exercises.Rectangulo;
import Exercises.Usuario;
import Exercises.UsuarioPremium;
import Exercises.UsuarioRegular;
import Exercises.Vehiculo;

/**
 * Pruebas de las prácticas adicionales (los cuatro pilares de POO).
 * Se mantienen separadas de Tests.java, que no se modifica.
 */
public class TestsPOO {
    static int fallas = 0;

    static void verificar(boolean condicion, String nombre) {
        System.out.println((condicion ? "[OK]    " : "[FALLA] ") + nombre);
        if (!condicion) {
            fallas++;
        }
    }

    static boolean lanza(Runnable accion) {
        try {
            accion.run();
            return false;
        } catch (IllegalArgumentException | IllegalStateException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        // Encapsulamiento
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100);
        cuenta.depositar(50);
        verificar(cuenta.getSaldo() == 150, "CuentaBancaria: depositar suma al saldo");
        cuenta.retirar(30);
        verificar(cuenta.getSaldo() == 120, "CuentaBancaria: retirar resta del saldo");
        verificar(lanza(() -> cuenta.depositar(-10)), "CuentaBancaria: rechaza depósitos negativos");
        verificar(lanza(() -> cuenta.retirar(1000)), "CuentaBancaria: rechaza retiros mayores al saldo");
        verificar(cuenta.getSaldo() == 120, "CuentaBancaria: el saldo no cambia tras operaciones inválidas");
        verificar(lanza(() -> new CuentaBancaria(" ", 0)), "CuentaBancaria: titular obligatorio");

        // Abstracción
        List<Figura> figuras = Arrays.asList(new Circulo(1), new Rectangulo(2, 3));
        verificar(Math.abs(figuras.get(0).calcularArea() - Math.PI) < 1e-9, "Circulo: área = PI * r^2");
        verificar(figuras.get(1).calcularArea() == 6, "Rectangulo: área = base * altura");
        verificar(lanza(() -> new Circulo(0)), "Circulo: rechaza radio <= 0");
        verificar(lanza(() -> new Rectangulo(2, -1)), "Rectangulo: rechaza dimensiones <= 0");

        // Herencia
        Vehiculo auto = new Automovil("Nissan", "Versa", 4);
        Vehiculo moto = new Motocicleta("Honda", "Rebel", false);
        verificar(auto.mostrarInformacion().equals("Nissan Versa - Puertas: 4"), "Automovil: hereda marca y modelo");
        verificar(moto.mostrarInformacion().equals("Honda Rebel - Canastilla: false"), "Motocicleta: hereda marca y modelo");
        verificar(lanza(() -> new Automovil("VW", "Vento", 0)), "Automovil: rechaza puertas <= 0");

        // Polimorfismo
        List<Notificacion> notificaciones = Arrays.asList(
                new NotificacionCorreo("alumno@ejemplo.com"),
                new NotificacionConsola());
        for (Notificacion notificacion : notificaciones) {
            notificacion.enviar("La actividad fue registrada");
        }
        verificar(notificaciones.size() == 2, "Notificacion: una misma llamada para ambas implementaciones");

        // Integración: biblioteca
        Biblioteca biblioteca = new Biblioteca();
        Libro l1 = new Libro("Uno");
        Libro l2 = new Libro("Dos");
        Libro l3 = new Libro("Tres");
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarLibro(l3);
        Usuario regular = new UsuarioRegular("Ana");
        Usuario premium = new UsuarioPremium("Luis");
        verificar(regular.getMaximoPrestamos() == 2 && premium.getMaximoPrestamos() == 5,
                "Usuario: cada tipo tiene su límite de préstamos");
        biblioteca.prestarLibro(l1, regular);
        biblioteca.prestarLibro(l2, regular);
        verificar(lanza(() -> biblioteca.prestarLibro(l3, regular)), "Biblioteca: respeta el límite del usuario regular");
        verificar(lanza(() -> biblioteca.prestarLibro(l1, premium)), "Biblioteca: no presta un libro ya prestado");
        biblioteca.prestarLibro(l3, premium);
        verificar(l3.estaPrestado(), "Biblioteca: el usuario premium puede pedir el libro libre");
        biblioteca.devolverLibro(l1, regular);
        verificar(!l1.estaPrestado() && biblioteca.prestamosDe(regular) == 1, "Biblioteca: devolver libera el libro");
        verificar(lanza(() -> biblioteca.devolverLibro(l2, premium)), "Biblioteca: no acepta devoluciones ajenas");
        verificar(lanza(() -> biblioteca.prestarLibro(new Libro("Externo"), premium)),
                "Biblioteca: no presta libros que no son suyos");

        System.out.println(fallas == 0);
    }
}
