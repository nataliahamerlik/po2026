package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null || dt <= 0 || v <= 0) {
            return;
        }

        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        if (odleglosc == 0) {
            return;
        }

        double krok = v * dt;

        if (krok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    public boolean rowna(Pozycja inna) {
        if (inna == null) {
            return false;
        }
        double eps = 1e-6;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    }
}