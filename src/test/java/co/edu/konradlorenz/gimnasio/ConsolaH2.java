package co.edu.konradlorenz.gimnasio;

import org.h2.tools.Console;

/** Abre la página de H2 para ejecutar consultas SQL a mano. */
public class ConsolaH2 {
    public static void main(String[] args) throws Exception {
        Console.main("-web", "-browser");
    }
}