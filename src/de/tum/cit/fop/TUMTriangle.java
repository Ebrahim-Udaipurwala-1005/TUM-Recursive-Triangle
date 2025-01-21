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
        // Create the initial blue triangle if the list is empty
        if (triangles.isEmpty()) {
            Point p1 = new Point(x, y);
            Point p2 = new Point(x, y + sideSize);
            Point p3 = new Point(x + (Math.sqrt(3) / 2) * sideSize, y + (sideSize / 2));
            triangles.add(new Triangle(p1, p2, p3, PAINT_BLUE));
        }

        // End the recursion when depth reaches zero
        if (depth == 0) {
            return;
        }

        // Halve the side size for the smaller triangles
        double halfSide = sideSize / 2;

        // Calculate the vertices of the white triangle
        Point p1 = new Point(x, y + halfSide);
        Point p2 = new Point(x + (Math.sqrt(3) / 2) * halfSide, y + (halfSide / 2));
        Point p3 = new Point(x + (Math.sqrt(3) / 2) * halfSide, y + (halfSide * 3 / 2));
        triangles.add(new Triangle(p1, p2, p3, PAINT_WHITE));

        // Recursive calls for the smaller triangles
        createTUMTriangle(y, x, sideSize, depth - 1); // Top triangle
        createTUMTriangle(y + sideSize, x, sideSize, depth - 1); // Bottom-left triangle
        createTUMTriangle(y + (sideSize / 2), x + (Math.sqrt(3) / 2) * sideSize, sideSize, depth - 1); // Bottom-right triangle
    }


    @Override
    public void start(Stage stage) {
        this.triangles = new ArrayList<>();

        SimplePad simplePad = new SimplePad(400 * Math.sqrt(3) / 2, 400);
        stage.setTitle("TUM triangle");
        stage.setScene(simplePad);
        stage.setResizable(false);
        stage.show();

        createTUMTriangle(0, 0, 400, 1);

        for (Triangle triangle : triangles) {
            simplePad.drawTriangle(triangle);
        }
    }
}
