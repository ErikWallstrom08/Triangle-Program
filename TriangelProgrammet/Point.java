package TriangelProgrammet;

//Coordinate in a 2D-system.                      Done: a) 1, 2(?) etc
public class Point {
    public double xCoordinate;
    public double yCoordinate;
    public double distanceToOrigo;

    double moveHorizontalBy = 2;                //Positive value = move right, negative = move left - (change here to adjust)
    double moveVerticalBy = 2;                  //Positive value = move up, negative = move down

    public Point(double xCoordinate, double yCoordinate){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    public void calculateOrigoDistance(double xCoordinate, double yCoordinate){
        distanceToOrigo = Math.sqrt(Math.pow(xCoordinate, 2) + Math.pow(yCoordinate, 2));
    }

    public void moveHorizontal(double moveHorizontalBy){      // uppgift a)2:
        xCoordinate += moveHorizontalBy;
    }
    public void moveVertical(double moveVerticalBy){
        yCoordinate += moveVerticalBy;
    }
}
