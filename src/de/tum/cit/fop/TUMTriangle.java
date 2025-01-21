package de.tum.cit.fop;

import javafx.application.Application;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class TUMTriangle extends Application {

    private static final Color PAINT_BLUE = Color.valueOf("#316EB2");
    private static final Color PAINT_WHITE = Color.valueOf("#ffffff");

    private List<Triangle> triangles = new ArrayList<>();

    /**
     * Creates the TUM triangle recursively by adding the generated triangles to the triangles
     * attribute in the object.
     *
     * @param x       The offset from the x
     * @param y       The offset from the y
     * @param sideSize The sideSize of the triangle
     * @param depth    The recursion depth
     */
    public void createTUMTriangle(double y, double x, double sideSize, int depth) {
        double height = sideSize * Math.sqrt(3) / 2;
        double halfSide = sideSize / 2;

        if (depth == 0) {
            return;
        }

        if (triangles.isEmpty()) {
            Point p1 = new Point(x, y);
            Point p2 = new Point(x, y + sideSize);
            Point p3 = new Point(x + height, y + halfSide);
            triangles.add(new Triangle(p1, p2, p3, PAINT_BLUE));
        }

        Point wp1 = new Point(x, y + sideSize);
        Point wp2 = new Point(x + height, y + halfSide);
        Point wp3 = new Point(x + height, y + halfSide * 3);
        triangles.add(new Triangle(wp1, wp2, wp3, PAINT_WHITE));

        createTUMTriangle(y, x, sideSize, depth - 1);
        createTUMTriangle(y + sideSize, x, sideSize, depth - 1);
        createTUMTriangle(y + halfSide, x + height, sideSize, depth - 1);
    }

    @Override
    public void start(Stage stage) {
        this.triangles = new ArrayList<>();

        SimplePad simplePad = new SimplePad(400 * Math.sqrt(3) / 2, 400);
        stage.setTitle("TUM triangle");
        stage.setScene(simplePad);
        stage.setResizable(false);
        stage.show();

        createTUMTriangle(0, 0, 400, 5);

        for (Triangle triangle : triangles) {
            simplePad.drawTriangle(triangle);
        }
    }
}
