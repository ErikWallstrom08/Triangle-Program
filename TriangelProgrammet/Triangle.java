package TriangelProgrammet;

public class Triangle {

    double p1;
    double p2;
    double p3;

    double changeP1 = (x,y);           //Kan man ha x och y som "placeholder" och om de inte ändras så ändras inte punkten, utan förblir samma?
    double changeP2 = (x,y);
    double changeP3 = (x,y);

    public record coordinate(double x, double y) {}

    coordinate p1 = new coordinate(0,0);
    coordinate p2 = new coordinate(0,2);
    coordinate p3 = new coordinate(2,0);

    public calculateCircumference(p1, p2, p3) {

        lineDistance1 = Math.sqrt(Math.pow(p1,2) + Math.pow(p1, 2));  //Göra en för varje linje i triangeln, men måste uppdatera först så stämmer. (Denna är bara kopierad från annan fil)
        lineDistance2 = Math.sqrt(Math.pow(p2,2) + Math.pow(p2,2));
        lineDistance3 = Math.sqrt(Math.pow(p3,2) + Math.pow(p3,2));

        circumference = lineDistance1 + lineDistance2 + lineDistance3;
    }

    public void getTriangleCoordinates(){
        System.out.println("Point 1 has these coordinates: ", p1);
        System.out.println("Point 2 has these coordinates: ", p2);
        System.out.println("Point 3 has these coordinates: ", p3);
    }

    public void changeCoordinateP1(Point.p1,x,y){
        Point.p1 = p1(x,y);
    }

    public void changeCoordinateP2(Point.p2,x,y){
        Point.p2 = p2(x,y);
    }

    public void changeCoordinateP3(Point.p3,x,y){
        Point.p3 = p3(x,y);
    }
}
