public class Plot{
	private String id;
	private PlotType plotType;
	private PlotShape plotShape;
	private boolean isAvailable=true;
	private double [] dimensions;
	
	Plot(int street,int houseNo,PlotType type,PlotShape shape,double l,double w)
	{
		this.id=String.format("%d-%03d",street,houseNo);
		this.plotType=type;
		this.plotShape=shape;
		dimensions=new double[2];
		dimensions[0]=l;
		dimensions[1]=w;
	}

	Plot(int street,int houseNo,PlotType type,PlotShape shape,double f,double b,double d)
	{
		this.id=String.format("%d-%03d",street,houseNo);
		this.plotType=type;
		this.plotShape=shape;
		dimensions=new double[3];
		dimensions[0]=f;
		dimensions[1]=b;
		dimensions[2]=d;
	}

	Plot(int street,int houseNo,PlotType type,PlotShape shape,double w1,double d1,double w2,double d2)
	{
		this.id=String.format("%d-%03d",street,houseNo);
		this.plotType=type;
		this.plotShape=shape;
		dimensions=new double[4];
		dimensions[0]=w1;
		dimensions[1]=d1;
		dimensions[2]=w2;
		dimensions[3]=d2;
	}

	Plot(Plot p)
	{
		this.id=p.id;
		this.plotShape=p.plotShape;
		this.plotType=p.plotType;
		dimensions=new double[p.dimensions.length];
		for(int i=0;i<p.dimensions.length;i++)
			this.dimensions[i]=p.dimensions[i];
	}

	public String getPlotId()
	{
		return this.id;
	}

	public void setPlotId(String id)
	{
		this.id=id;
	}

	public PlotType getPlotType()
	{
		return this.plotType;
	}

	public PlotShape getPlotShape()
	{
		return this.plotShape;
	}

	public double getPlotPrice()
	{
		return plotType.getPrice();
	}

	public double[] getPlotDimensions()
	{
		return dimensions;
	}

	public String getType()
	{
		return "Non Corner";
	}

	public boolean isAvailable()
	{
		return isAvailable;
	}

	public double getPlotArea()
	{
		if((plotShape==PlotShape.RECTANGLE))
		{
			return dimensions[0]*dimensions[1];
		}
		else if((plotShape==PlotShape.TRAPEZOID))
		{
			return ((dimensions[0]+dimensions[1])/2)*dimensions[2];
		}
		else if((plotShape==PlotShape.L_SHAPE))
		{
			return (dimensions[0]*dimensions[1])+(dimensions[2]*dimensions[3]);
		}
		return 0;
	}

	public boolean book()
	{
		boolean success=false;
		if(this.isAvailable)
		{
			isAvailable=false;
			System.out.println("your booking has been successfully");
			success=true;
		}
		else
			System.out.println("Item is already booked");

		return success;
	}

	public boolean cancel()
	{
		boolean success=false;
		if(!this.isAvailable)
		{
			isAvailable=true;
			success=true;
			System.out.println("Booking canceled successfully");
		}
		else
			System.out.println("Item is already not booked");

		return success;
	}
	@Override
	public String toString()
	{
		return String.format("%-8S :%-15S:%-13S:%-8.2f:%-12.2f:%-10S",id,plotType,plotShape,
				getPlotArea(),getPlotPrice(),(isAvailable)?"Available":"Booked");
	}
}

	