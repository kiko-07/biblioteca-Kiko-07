import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();
    private static final int DIAS_SIN_MULTA = 15;
    private static final double MULTA_POR_DIA = 0.25;
    private static final double MULTA_MAXIMA = 5.0;
    private static final int ANYO_NOVEDAD = 2025;
    private static final int EDAD_INFANTIL_MAX = 14;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void addLibro(Libro l) {
        libros.add(l);
    }

    public void addSocio(Socio s) {
        socios.add(s);
    }

    public Libro buscarPorTitulo(String titulo) {
        for (Libro l : libros) {
            if (titulo != null && titulo.equals(l.getT())) {
                return l;
            }
        }
        return null;
    }

    public boolean prestar(Libro l, Socio s, int dia) {
        if (l.isPrestado()) {
            System.out.println("ERROR: " + l.getT() + " ya esta prestado");
            return false;
        }
        int cont = contarPrestamosSocio(s);
        if (cont >= s.max()) {
            System.out.println("ERROR: " + s.getNombre() + " ha llegado al maximo de prestamos");
            return false;
        }
        registrarPrestamo(l, s, dia);
        return true;
    }

    private int contarPrestamosSocio(Socio s) {
        int cont = 0;
        for (Prestamo p : prestamos) {
            if (p.getS().getDni().equals(s.getDni())) {
                cont++;
            }
        }
        return cont;
    }

    private void registrarPrestamo(Libro l, Socio s, int dia) {
        l.setPrestado(true);
        prestamos.add(new Prestamo(l, s, dia));
        System.out.println("Prestamo: " + l.getT() + " -> " + s.getNombre() + " " + s.getApellidos());
    }

    public double devolver(Libro l, int hoy) {
        Prestamo enc = null;
        for (Prestamo p : prestamos) {
            if (p.getL() == l) {
                enc = p;
            }
        }
        if (enc == null) {
            System.out.println("ERROR: " + l.getT() + " no esta prestado");
            return 0;
        }
        // calcular multa
        int x = hoy - enc.getD();
        double m = 0;
        if (x > DIAS_SIN_MULTA) {
            m = (x - DIAS_SIN_MULTA) * MULTA_POR_DIA;
            if (m > MULTA_MAXIMA) {
                m = MULTA_MAXIMA;
            }
        }
        prestamos.remove(enc);
        historico.add(enc);
        l.setPrestado(false);
        System.out.println("Devolucion: " + l.getT() + " (" + x + " dias) multa: " + m);
        return m;
    }

    public boolean esNovedad(Libro l) {
        return l.getAnyo() >= ANYO_NOVEDAD;
    }

    public void informe(int hoy) {
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
        int disp = 0;
        int prest = 0;
        for (Libro l : libros) {
            if (l.isPrestado()) {
                prest++;
            } else {
                disp++;
            }
        }
        System.out.println("Libros: " + libros.size() + " (disponibles: " + disp + ", prestados: " + prest + ")");
        System.out.println("--- Prestamos activos ---");
        double total = 0;
        for (Prestamo p : prestamos) {
            // calcular multa
            int x = hoy - p.getD();
            double m = 0;
            if (x > DIAS_SIN_MULTA) {
                m = (x - DIAS_SIN_MULTA) * MULTA_POR_DIA;
                if (m > MULTA_MAXIMA) {
                    m = MULTA_MAXIMA;
                }
            }
            total = total + m;
            System.out.println(p.getL().getT() + " | " + p.getS().getNombre() + " " + p.getS().getApellidos()
                    + " | " + x + " dias | multa: " + m);
        }
        System.out.println("Multas pendientes: " + total);
        System.out.println("--- Novedades disponibles ---");
        for (Libro l : libros) {
            if (esNovedad(l) && !l.isPrestado()) {
                System.out.println(l.getT() + " (" + l.getAutor() + ", " + l.getAnyo() + ")");
            }
        }
        System.out.println("--- Socios ---");
        int inf = 0;
        int adu = 0;
        for (Socio s : socios) {
            if (s.getEdad() < EDAD_INFANTIL_MAX) {
                inf++;
            } else {
                adu++;
            }
        }
        System.out.println("Infantiles: " + inf + " | Adultos: " + adu);
        System.out.println("Devoluciones registradas: " + historico.size());
    }

    private void imprimirLibro(Libro l) {
        System.out.println(l.getT() + " (" + l.getAutor() + ")");
    }
}