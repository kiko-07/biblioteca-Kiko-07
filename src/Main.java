public class Main {

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Municipal de Xabia");

        Libro l1 = new Libro("El Quijote", "Miguel de Cervantes", "978-84-376-0494-7", 1605);
        Libro l2 = new Libro("La sombra del viento", "Carlos Ruiz Zafon", "978-84-08-04364-5", 2001);
        Libro l3 = new Libro("Manolito Gafotas", "Elvira Lindo", "978-84-204-4808-1", 1994);
        Libro l4 = new Libro("El dragon de Xabia", "Marta Sendra", "978-84-123-4567-0", 2025);
        Libro l5 = new Libro("Codigo limpio", "Robert C. Martin", "978-84-415-3210-6", 2012);
        Libro l6 = new Libro("Mares de la Marina Alta", "Pere Llorca", "978-84-999-0001-2", 2026);
        b.addLibro(l1);
        b.addLibro(l2);
        b.addLibro(l3);
        b.addLibro(l4);
        b.addLibro(l5);
        b.addLibro(l6);

        Socio s1 = new Socio("Ana", "Garcia Pons", "11111111A", "600111222", "ana@correo.es", 34);
        Socio s2 = new Socio("Leo", "Marti Ferrer", "22222222B", "600333444", "leo@correo.es", 11);
        Socio s3 = new Socio("Nuria", "Bolufer Vives", "33333333C", "600555666", "nuria@correo.es", 52);
        b.addSocio(s1);
        b.addSocio(s2);
        b.addSocio(s3);

        double total = 0;
        b.prestar(l1, s1, 1);
        b.prestar(l3, s2, 5);
        b.prestar(l1, s3, 9);
        total = total + b.devolver(l1, 20);
        b.prestar(l5, s1, 22);
        b.prestar(l4, s2, 24);
        b.prestar(l6, s2, 25);
        total = total + b.devolver(l3, 40);
        total = total + b.devolver(l2, 41);
        System.out.println("Recaudado en multas: " + total);

        Libro buscado = b.buscarPorTitulo("La sombra del viento");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getT() + " de " + buscado.getAutor());
            b.prestar(buscado, s3, 42);
        }

        b.informe(50);
    }
}
