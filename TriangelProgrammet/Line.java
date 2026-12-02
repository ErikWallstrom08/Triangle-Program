package TriangelProgrammet;

public class Line {
    public Point point1;
    public Point point2;
    public Point point3;
    public Point point4;
    double lineDistance;
    double extensionFactor = 1.5;
    double lineDistanceExtended;
    double k1;
    double k2;
    boolean parallellToOriginal;

    public double calculateLineDistance(Point point1, Point point2){                                                           //Uppgift: b1
        lineDistance = Math.sqrt(Math.pow(point1.xCoordinate - point2.xCoordinate,2) + (Math.pow(point1.yCoordinate - point2.yCoordinate,2)));
        return lineDistance;
    }


    public void extendLine(double lineDistance, double extensionFactor){                      //Should I do this, or move one of the points further away?         //b2
        double lineDistanceExtended = lineDistance * extensionFactor;
    }

    public boolean determineIfParallel(Point point1, Point point2, Point point3, Point point4){     //Keep line 1 as two points or make an array or something that is named line 1 containing points?   //b3

        //First line k-value:
        k1 = (point2.yCoordinate - point1.yCoordinate) / (point2.xCoordinate - point1.xCoordinate);
        k2 = (point4.yCoordinate - point3.yCoordinate) / (point4.xCoordinate - point3.xCoordinate);

        if (k1 == k2) {
            return parallellToOriginal = true;
        } else {
            return parallellToOriginal = false;
        }
    }

}
