public class Park{
	Plot park;
	String name;
	Park(String name,int numPark,double l,double w)
	{
		park=new Plot(7,numPark,PlotType.PARK,PlotShape.RECTANGLE,l,w);
		this.name=name;
	}
	
	Park(Park s)
	{
		this.name=s.name;
		park=new Plot(s.park);
	}

	public String getParkName()
	{
		return name;
	}
	
	public void setParkId(String id)
	{
		park.setPlotId(id);
	}
	public String getParkId()
	{
		return park.getPlotId();
	}
	public void setParkName(String name)
	{
		this.name=name;
	}
	
	public double getParkArea()
	{
		return park.getPlotArea();
	}

	public double[] getParkDimension()
	{
		return park.getPlotDimensions();
	}
	
	public String getParkShape()
	{
		return park.getPlotShape().toString();
	}
	
	@Override
	public String toString()
	{
		return String.format("%s %s %.2f ",name,getParkShape(),getParkArea());
	}
}