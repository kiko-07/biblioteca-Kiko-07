public class Main {

    private static final int DIA_INFORME = 50;

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Municipal de Xabia");

        Libro[] libros = cargarLibros(b);
        Socio[] socios = cargarSocios(b);
        ejecutarPruebasPrestamos(b, libros, socios);
        probarBusqueda(b, libros[1], socios[2]);

        b.informe(DIA_INFORME);
    }

    private static Libro[] cargarLibros(Biblioteca b) {
        Libro[] libros = {
                new Libro("El Quijote", "Miguel de Cervantes", "978-84-376-0494-7", 1605),
                new Libro("La sombra del viento", "Carlos Ruiz Zafon", "978-84-08-04364-5", 2001),
                new Libro("Manolito Gafotas", "Elvira Lindo", "978-84-204-4808-1", 1994),
                new Libro("El dragon de Xabia", "Marta Sendra", "978-84-123-4567-0", 2025),
                new Libro("Codigo limpio", "Robert C. Martin", "978-84-415-3210-6", 2012),
                new Libro("Mares de la Marina Alta", "Pere Llorca", "978-84-999-0001-2", 2026)
        };
        for (Libro l : libros) {
            b.addLibro(l);
        }
        return libros;
    }

    private static Socio[] cargarSocios(Biblioteca b) {
        Socio[] socios = {
                new Socio("Ana", "Garcia Pons", "11111111A", "600111222", "ana@correo.es", 34),
                new Socio("Leo", "Marti Ferrer", "22222222B", "600333444", "leo@correo.es", 11),
                new Socio("Nuria", "Bolufer Vives", "33333333C", "600555666", "nuria@correo.es", 52)
        };
        for (Socio s : socios) {
            b.addSocio(s);
        }
        return socios;
    }

    private static void ejecutarPruebasPrestamos(Biblioteca b, Libro[] libros, Socio[] socios) {
        double total = 0;
        b.prestar(libros[0], socios[0], 1);
        b.prestar(libros[2], socios[1], 5);
        b.prestar(libros[0], socios[2], 9);
        total += b.devolver(libros[0], 20);
        b.prestar(libros[4], socios[0], 22);
        b.prestar(libros[3], socios[1], 24);
        b.prestar(libros[5], socios[1], 25);
        total += b.devolver(libros[2], 40);
        total += b.devolver(libros[1], 41);
        System.out.println("Recaudado en multas: " + total);
    }

    private static void probarBusqueda(Biblioteca b, Libro original, Socio s3) {
        Libro buscado = b.buscarPorTitulo(original.getT());
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getT() + " de " + buscado.getAutor());
            b.prestar(buscado, s3, 42);
        }
    }
}