import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) {
        String path = "source.txt";

        if (args.length > 0) {
            path = args[0];
        }

        File file = new File(path);
        Shape shape = new Shape();
        int count = 0;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNext()) {
                String[] xy = sc.next().split(",", -1);

                if (xy.length != 2) {
                    System.out.println("Invalid point format");
                    return;
                }

                double x = Double.parseDouble(xy[0]);
                double y = Double.parseDouble(xy[1]);

                shape.addPoint(new Point(x, y));
                count++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid coordinates");
            return;
        }

        if (count != 10) {
            System.out.println("The file must contain 10 points");
            return;
        }

        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Longest side: " + shape.getLongestSide());
        System.out.println("Average side: " + shape.getAverageSide());
    }
}
