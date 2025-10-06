package pkg;

public class Triangle {
    private double heigth,breadth;
    public void setTrinagle(double hg,double br){
        heigth=hg;
        breadth=br;
    }
    public void area(){
        double area=(heigth*breadth)/2;
        System.out.println("Area of Triangle is"+area);
    }
    
}
