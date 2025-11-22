public class Point {

    private double x;
    private double y;

    // Constructeur
    public Point(double x, double y) {
        setX(x);
        setY(y);
    }

    // Getters
    public double getX() { return x; }
    public double getY() { return y; }

    // Setters avec validation
    public void setX(double x) {
        if (x >= 0) this.x = x;
        else System.out.println("Valeur x négative ignorée : " + x);
    }

    public void setY(double y) {
        if (y >= 0) this.y = y;
        else System.out.println("Valeur y négative ignorée : " + y);
    }

    // Déplacer le point sans jamais devenir négatif
    public void deplacer(double dx, double dy) {
        if (x + dx >= 0) x += dx;
        else System.out.println("Déplacement impossible : x deviendrait négatif");

        if (y + dy >= 0) y += dy;
        else System.out.println("Déplacement impossible : y deviendrait négatif");
    }

    // Distance à l’origine
    public double distanceToOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
