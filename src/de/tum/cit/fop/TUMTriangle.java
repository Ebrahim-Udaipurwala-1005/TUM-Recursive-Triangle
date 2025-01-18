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
        // Calculate the height of the triangle
        double height = (Math.sqrt(3) / 2) * sideSize;

        if (depth == 0) {
            return;
        }

        if (depth == 1) {
            // Main large blue triangle at depth 1
            addBlueTriangle(x, y, sideSize, height);

            // Small white triangle in the middle
            addWhiteTriangle(x + sideSize / 4, y - height / 2, sideSize / 2, height);
            return;
        }

        // Recursive calls to create smaller TUM triangles
        createTUMTriangle(x, y, sideSize / 2, depth - 1);
        createTUMTriangle(x + sideSize / 2, y, sideSize / 2, depth - 1);
        createTUMTriangle(x + sideSize / 4, y - height / 2, sideSize / 2, depth - 1);

        // Main large blue triangle (this ensures all white triangles are drawn first)
        addBlueTriangle(x, y, sideSize, height);
    }

    private void addBlueTriangle(double x, double y, double sideSize, double height) {
        Point p1 = new Point(x, y);
        Point p2 = new Point(x + sideSize, y);
        Point p3 = new Point(x + sideSize / 2, y - height);
        Triangle blueTriangle = new Triangle(p1, p2, p3, PAINT_BLUE);
        triangles.add(blueTriangle);
    }

    private void addWhiteTriangle(double x, double y, double sideSize, double height) {
        Point wp1 = new Point(x, y);
        Point wp2 = new Point(x + sideSize, y);
        Point wp3 = new Point(x + sideSize / 2, y - height);
        Triangle whiteTriangle = new Triangle(wp1, wp2, wp3, PAINT_WHITE);
        triangles.add(whiteTriangle);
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
