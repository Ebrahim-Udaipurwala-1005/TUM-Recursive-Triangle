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
        //Add the blue triangle
        if (triangles.isEmpty()) {
                Point bp1 = new Point(x, y);
                Point bp2 = new Point(x, y + sideSize);
                Point bp3 = new Point(x + (Math.sqrt(3) / 2) * sideSize, y + (sideSize / 2));
                triangles.add(new Triangle(bp1, bp2, bp3, PAINT_BLUE));
        }

        //Stop recursion at depth 0
        if (depth == 0) {
            return;
        }

        // Halve the size for the next level of triangles
        double halfSideSize = sideSize / 2;

        // Create the white triangle in the middle
        Point wp1 = new Point(x, y + halfSideSize);
        Point wp2 = new Point(x + (Math.sqrt(3) / 2) * halfSideSize, y + (halfSideSize / 2));
        Point wp3 = new Point(x + (Math.sqrt(3) / 2) * halfSideSize, y + (halfSideSize * 3 / 2));
        triangles.add(new Triangle(wp1, wp2, wp3, PAINT_WHITE));

        // Recursive calls for the smaller blue triangles
        createTUMTriangle(y, x, halfSideSize, depth - 1); // Top
        createTUMTriangle(y + halfSideSize, x, halfSideSize, depth - 1); // Bottom-left
        createTUMTriangle(y + (halfSideSize / 2), x + (Math.sqrt(3) / 2) * halfSideSize, halfSideSize, depth - 1); // Bottom-right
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
