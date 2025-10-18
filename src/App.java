public class App {
    public static void main(String[] args) throws Exception {
        int solfin = 0;
        System.out.println("CUESTIONARIO DE 1º DAM");
        System.out.println("""
                1. ¿Cuál de los siguientes tipos de datos de Java tiene más precisión?
                a) int
                b) dobule
                c) float
                """);
        String sol1 = System.console().readLine("=> ");

        if (sol1.equals("b")){
            solfin++;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.println("""
                2. ¿Cuál es el lenguaje que se utiliza para hacer consultas en las bases de dastos?
                a) XML
                b) SELECT
                c) SQL
                """);
        String sol2 = System.console().readLine("=> ");

        if (sol2.equals("c")){
            solfin++;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.println("""
                3. Para insertar un hiperenlace en una página se utiliza la etiqueta...
                a) href
                b) a
                c) link
                """);
        String sol3 = System.console().readLine("=> ");

        if (sol3.equals("b")){
            solfin++;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.println("""
                4. ¿En que directorio se encuentran los archivos de configuración de Linux?
                a) /etc
                b) /config
                c) /cfg
                """);
        String sol4 = System.console().readLine("=> ");

        if (sol4.equals("a")){
            solfin++;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.println("""
                5. ¿Cuál de las siguientes memorias es volátil?
                a) RAM
                b) EPROM
                c) ROM
                """);
        String sol5 = System.console().readLine("=> ");

        if (sol5.equals("a")){
            solfin++;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.printf("Ha obtenido %d puntos.", solfin);
    }
}
