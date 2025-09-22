# TUM Recursive Triangle

This project is a solution to the "TUM Recursive Triangle" exercise for the **INHN0002 Fundamentals of Programming** course, taught by Prof. Dr. Stefan Wagner. This exercise was a practical application of **recursion** and **JavaFX** to draw a fractal known as the TUM Triangle. The core task was to implement a recursive method that generates the pattern by drawing smaller white triangles on top of a main blue one.

---

## Solution Overview

The solution is a JavaFX application that uses a recursive function, `createTUMTriangle()`, to generate the TUM Triangle fractal. The method takes parameters for the triangle's position (`x`, `y`), size (`sideSize`), and recursion depth (`depth`). The recursion stops when the depth is zero, at which point no triangles are added. For each successive depth, the method adds three smaller triangles, demonstrating the recursive nature of the pattern. The solution correctly handles the layering of the triangles to ensure they are visible.

---

## Implemented Functionalities

The solution successfully implements the `createTUMTriangle()` method as a recursive function.

* **Base Case (`depth == 0`)**: The method's base case correctly handles a recursion depth of `0` by returning an empty list of triangles, stopping the recursion.
* **Main Triangle**: The solution correctly draws a single large blue triangle at the start to form the foundation of the pattern.
* **Recursive Step**: For a recursion depth greater than `0`, the method does the following:
    * It calculates the position and size of three new, smaller triangles.
    * It creates and adds these new triangles to the `triangles` list.
    * It then recursively calls itself three times, one for each of the new triangles, with a reduced depth (`depth - 1`). This process continues until the base case is reached, creating the self-similar fractal pattern.
* **Visibility**: The order in which the triangles are added to the list is crucial for correct rendering, as later-added triangles are drawn on top of earlier ones. The solution ensures that the main blue triangle is drawn first, followed by the white triangles in the correct order to form the complete pattern.

## Running the Application

To run the application, the provided Gradle task `run` should be executed. This starts the JavaFX application and displays the generated TUM Triangle.
