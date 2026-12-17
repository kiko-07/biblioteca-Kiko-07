public class Prestamo {

    private Libro l;
    private Socio s;
    private int d;

    public Prestamo(Libro l, Socio s, int d) {
        this.l = l;
        this.s = s;
        this.d = d;
    }

    public Libro getL() {
        return l;
    }

    public Socio getS() {
        return s;
    }

    public int getD() {
        return d;
    }

    // calcula la multa
    public double calc(int hoy) {
        int x = hoy - d;
        double m = 0;
        if (x > 15) {
            m = (x - 15) * 0.25;
            if (m > 5) {
                m = 5;
            }
        }
        return m;
    }
}
