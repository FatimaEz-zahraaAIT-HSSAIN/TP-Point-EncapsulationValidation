import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        // 1. Créer une ArrayList
        ArrayList<Point> points = new ArrayList<>();

        // 2. Ajouter plusieurs points
        points.add(new Point(3, 4));
        points.add(new Point(1, 2));
        points.add(new Point(0, 5));
        points.add(new Point(2, 1));

        // 3. Afficher tous les points
        System.out.println("Liste des points :");
        for (Point p : points) {
            System.out.println(p);
        }

        // 4. Trouver le point le plus proche de l’origine
        Point closest = getClosestToOrigin(points);

        System.out.println("\nLe point le plus proche de l’origine est : " + closest);
    }

    // Méthode pour trouver le point le plus proche de (0,0)
    public static Point getClosestToOrigin(ArrayList<Point> points) {

        if (points.isEmpty()) return null;

        Point closest = points.get(0);

        for (int i = 1; i < points.size(); i++) {
            if (points.get(i).distanceToOrigin() < closest.distanceToOrigin()) {
                closest = points.get(i);
            }
        }

        return closest;
    }
}
