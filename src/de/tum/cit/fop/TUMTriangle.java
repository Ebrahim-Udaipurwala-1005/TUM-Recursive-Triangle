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
    public void createTUMTriangle(double x, double y, double sideSize, int depth) {
        if (depth == 0) {
            return;
        }

        double height = (Math.sqrt(3) / 2) * sideSize;

        // Add main blue triangle
        addTriangle(new Point(x, y), new Point(x + sideSize, y), new Point(x + sideSize / 2, y - height), PAINT_BLUE);

        if (depth > 1) {
            // Add white triangles recursively
            createTUMTriangle(x + sideSize / 4, y - height / 2, sideSize / 2, depth - 1);
            createTUMTriangle(x, y, sideSize / 2, depth - 1);
            createTUMTriangle(x + sideSize / 2, y, sideSize / 2, depth - 1);
        }

        // For depth 1, add a single central white triangle
        if (depth == 1) {
            addTriangle(new Point(x + sideSize / 4, y - height / 2),
                    new Point(x + 3 * sideSize / 4, y - height / 2),
                    new Point(x + sideSize / 2, y), PAINT_WHITE);
        } else {
            // Add three white triangles for depth > 1
            addTriangle(new Point(x + sideSize / 4, y - height / 2),
                    new Point(x + 3 * sideSize / 4, y - height / 2),
                    new Point(x + sideSize / 2, y), PAINT_WHITE);
            addTriangle(new Point(x + sideSize / 8, y - height / 4),
                    new Point(x + 3 * sideSize / 8, y - height / 4),
                    new Point(x + sideSize / 4, y), PAINT_WHITE);
            addTriangle(new Point(x + 5 * sideSize / 8, y - height / 4),
                    new Point(x + 7 * sideSize / 8, y - height / 4),
                    new Point(x + 3 * sideSize / 4, y), PAINT_WHITE);
        }
    }

    private void addTriangle(Point p1, Point p2, Point p3, Color color) {
        Triangle triangle = new Triangle(p1, p2, p3, color);
        triangles.add(triangle);
    }

    @Override
    public void start(Stage stage) {
        this.triangles = new ArrayList<>();

        SimplePad simplePad = new SimplePad(400 * Math.sqrt(3) / 2, 400);
        stage.setTitle("TUM triangle");
        stage.setScene(simplePad);
        stage.setResizable(false);
        stage.show();

        createTUMTriangle(0, 0, 400, 4);

        for (Triangle triangle : triangles) {
            simplePad.drawTriangle(triangle);
        }
    }
}
