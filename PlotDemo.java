public class PlotDemo{
	public static void main(String [] args)
	{
		Plot p1=new CornerPlot(1,1,PlotType.RES_5_MARLA,PlotShape.RECTANGLE,34,30);
		System.out.println(p1);
		p1.book();
		p1.book();
		System.out.println(p1);
		p1.cancel();
		p1.cancel();
		System.out.println(p1);
	}
}