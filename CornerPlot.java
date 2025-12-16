public class CornerPlot extends Plot{
	CornerPlot(int street,int houseNo,PlotType type,PlotShape shape,double w,double l)
	{
		super(street,houseNo,type,shape,w,l);
	}

	CornerPlot(int street,int houseNo,PlotType type,PlotShape shape,double f,double b,double d)
	{
		super(street,houseNo,type,shape,f,b,d);
	}

	CornerPlot(int street,int houseNo,PlotType type,PlotShape shape,double w1,double d1,double w2,double d2)
	{
		super(street,houseNo,type,shape,w1,d1,w2,d2);
	}

	CornerPlot(CornerPlot s)
	{
		super(s);
	}

	@Override
	public double getPlotPrice()
	{
		return super.getPlotPrice()+(super.getPlotPrice()*0.08);
	}

	@Override
	public String getType()
	{
		return "Corner";
	}

	@Override
	public String toString()
	{
		return String.format("%S %S",super.toString(),"Premium");
	}
}