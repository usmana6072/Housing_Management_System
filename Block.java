
public class Block{
	static char name='A';
	String blockName;
	int totalPlot=0;
	int totalCornerPlot=0;
	int bookedPlot=0;
	int bookedCornerPlot=0;
	Plot streets[][]=new Plot[5][];
	private Market market;
	Park park;
	//simple initiallizer block
	{
		for(int i=0;i<streets.length;i++)
			streets[i]=new Plot[10+i];
	}

	Block(Block s)//Copy Constructor
	{
		this.blockName=s.blockName;
		this.totalPlot=s.totalPlot;
		this.totalCornerPlot=s.totalCornerPlot;
		this.bookedPlot=s.bookedPlot;
		this.bookedCornerPlot=s.bookedCornerPlot;
		this.market=new Market(s.market);
		this.park=new Park(s.park);
		for(int i=0;i<streets.length;i++)
			for(int j=0;j<streets[i].length;j++)
				this.streets[i][j]=new Plot(s.streets[i][j]);
	}

	Block(char name)
	{
		this.blockName=""+name;
		park=new Park(blockName+" Park",1,18,25);
		for(int i=0;i<streets.length;i++)
		{
			int h=1;
			if(i==0)
				for(int j=0;j<streets[i].length;j++)
				{
					if(j!=0 && (j+1)%5==0)
					{      
					   if(j%4==0)
					   {
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.PARKING,PlotShape.RECTANGLE,10.5,13.5);
						totalCornerPlot++;
					   }
					   else
						streets[i][j]=new Plot(i+1,h++,PlotType.PARKING,PlotShape.RECTANGLE,10.5,13.5);
					}
					else if(j%4==0)
					{
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.RES_5_MARLA,PlotShape.RECTANGLE,10.5,13.5);
						totalCornerPlot++;
					}
					else
						streets[i][j]=new Plot(i+1,h++,PlotType.RES_5_MARLA,PlotShape.RECTANGLE,10.5,13.5);
					totalPlot++;
				}

			else if(i==1)
				for(int j=0;j<streets[i].length;j++)
				{
					if(j!=0 && (j+1)%5==0)
					   if(j%4==0)
					   {
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.PARKING,PlotShape.RECTANGLE,10.7,19.9);
						totalCornerPlot++;
					   }
					   else
						streets[i][j]=new Plot(i+1,h++,PlotType.PARKING,PlotShape.RECTANGLE,10.7,19.9);
					else if(j%4==0)
					{
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.RES_10_MARLA,PlotShape.RECTANGLE,10.7,19.9);
						totalCornerPlot++;
					}
					else
						streets[i][j]=new Plot(i+1,h++,PlotType.RES_10_MARLA,PlotShape.RECTANGLE,10.7,19.9);
					totalPlot++;
				}

			else if(i==2)
				for(int j=0;j<streets[i].length;j++)
				{
					if(j!=0 && (j+1)%5==0)
					   if(j%4==0)
					   {
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.PARKING,PlotShape.TRAPEZOID,10.9,16.9,30);
						totalCornerPlot++;
					   }
					   else
						streets[i][j]=new Plot(i+1,h++,PlotType.PARKING,PlotShape.TRAPEZOID,10.9,16.9,30);
					else if(j%4==0)
					{
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.RES_1_KANAL,PlotShape.TRAPEZOID,10.9,16.9,30);
						totalCornerPlot++;
					}
					else
						streets[i][j]=new Plot(i+1,h++,PlotType.RES_5_MARLA,PlotShape.RECTANGLE,10.7,19.9);
					totalPlot++;
				}

			else if(i==3)
				for(int j=0;j<streets[i].length;j++)
				{
					if(j%4==0)
					{
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.COMM_SHOP,PlotShape.RECTANGLE,8,9);
						totalCornerPlot++;
					}
					else
						streets[i][j]=new Plot(i+1,h++,PlotType.COMM_SHOP,PlotShape.RECTANGLE,8,9);
					totalPlot++;
				}

			else if(i==4)
				for(int j=0;j<streets[i].length;j++)
				{
					if(j%4==0)
					{
						streets[i][j]=new CornerPlot(i+1,h++,PlotType.COMM_OFFICE,PlotShape.RECTANGLE,15,25);
						totalCornerPlot++;
					}
					else
						streets[i][j]=new Plot(i+1,h++,PlotType.COMM_OFFICE,PlotShape.RECTANGLE,15,25);
					totalPlot++;
				}
		}
		market=new Market("Block "+blockName+" Market",18,40000);
	}

	Block(char name,int numShop)
	{
		this(name);
		market=new Market("Block "+blockName+" Market",numShop,40000);
	}

	Block(char name,int numShop,double price)
	{
		this(name,numShop);
		market.setPrice(price);
	}

	public String getBlockName()
	{
		return this.blockName;
	}

	public int getTotalPlot()
	{
		return this.totalPlot;
	}

	public int getTotalCornerPlot()
	{
		return this.totalCornerPlot;
	}
	
	public int getBookedPlot()
	{
		return bookedPlot;
	}
	
	public int getBookedCornerPlot()
	{
		return bookedCornerPlot;
	}

	public int getAvailablePlot()
	{
		return totalPlot-bookedPlot;
	}

	public int getAvailableCornerPlot()
	{
		return totalCornerPlot-bookedCornerPlot;
	}
	
	public String getMarketName()
	{
		return market.getMarketName();
	}
 
	public void setMarketName(String name)
	{
		market.setMarketName(name);
	}
	
	public int getTotalShop()
	{
		return market.getNumShop();
	}

	public int getBookedShop()
	{
		return market.getBookedShop();
	}

	public int getAvailableShop()
	{
		return market.getAvailableShop();
	}
	
	public double getShopPrice()
	{
		return market.getPrice();
	}

	public void setShopPrice(double p)
	{
		market.setPrice(p);
	}

	public void setParkName(String name)
	{
		park.setParkName(name);
	}

	public String getParkName()
	{
		return park.getParkName();
	}

	public double getParkArea()
	{
		return park.getParkArea();
	}

	public double[] getParkDimension()
	{	
		return park.getParkDimension();
	}
	
	public String getFirstAvailableByType(PlotType type)
	{
		for(int i=0;i<streets.length;i++)
			for(int j=0;j<streets[i].length;j++)
				if(streets[i][j].getPlotType()==type)
					if(streets[i][j].isAvailable())
					{
						StringBuilder s=new StringBuilder("Plot "+streets[i][j].getPlotId());
						s.append(" ( "+streets[i][j].getPlotType().toString());
						s.append(streets[i][j].getType());
						s.append(streets[i][j].getPlotArea()+ "su ");
						s.append(streets[i][j].getPlotPrice()+" PKR )");
						return s.toString();
					}
		System.out.println("Not plot of specified type is Available");
		return null;
	}

	public boolean bookPlot(String id)
	{
		for(int i=0;i<streets.length;i++)
			for(int j=0;j<streets[i].length;j++)
				if(streets[i][j].getPlotId().equals(id))
					if(streets[i][j].book())
					{
						bookedPlot++;
						if(streets[i][j] instanceof CornerPlot)
							bookedCornerPlot++;
						return true;
					}
		System.out.println("Cannot find specified seat");
		return false;
	}

	public boolean cancelPlot(String id)
	{
		for(int i=0;i<streets.length;i++)
			for(int j=0;j<streets[i].length;j++)
				if(streets[i][j].getPlotId().equals(id))
					if(streets[i][j].cancel())
					{
						bookedPlot--;
						if(streets[i][j] instanceof CornerPlot)
							bookedCornerPlot--;
						return true;
					}
		System.out.println("Cannot find specified seat");
		return false;
	}

	public boolean bookShop(String id)
	{
		return market.bookShop(id);
	}
	
	public boolean cancelShop(String id)
	{
		return market.cancelShop(id);
	}
	
	public void displayMarketLayout()
	{
		market.displayLayout();
	}
	
	public void displayMarketVerbose()
	{
		market.displayVerbose();
	}

	public void displayLayout()
	{
		System.out.println("----------------- Block "+blockName+"-----------------");
		System.out.println("[A: Available | B: Booked]");
		System.out.println();
		
		for(int i=0;i<streets.length;i++)
		{
			System.out.printf("Street %d : ",(i+1));
			for(int j=0;j<streets[i].length;j++)
			    System.out.printf("[%-5s %s] ",streets[i][j].getPlotId(),(streets[i][j].isAvailable())?"A":"B");
			System.out.println();
		}
		market.displayLayout();
		System.out.println("\n\n--------------- Park Details ---------------\n");
		System.out.printf("%-13S %-10S %-10S\n","Park Name","Shape","Area");
		System.out.printf("%-13S %-10S %-10.2f\n\n",park.getParkName(),park.getParkShape(),park.getParkArea());
	}

	public void displayVerbose()
	{
		
		System.out.println("----------------------- Block "+blockName+"----------------------- ");
		System.out.println();
		for(int i=0;i<streets.length;i++)
		{
			System.out.println("----------------------- Street "+(i+1)+"----------------------- ");
			System.out.println("[A: Available | B: Booked]\n");
		      System.out.printf("%-7s %-13s %-11s %-14s %-13s %-10s %-5s\n\n","Plot ID","Plot Type","Plot_Shape", 					"Location","Price (pkr)","Area (su)","Status");
			for(int j=0;j<streets[i].length;j++)
			{
				Plot s=streets[i][j];
			       System.out.printf("%-7s %-13s %-11s %-14s %-13.2f %-10.2f %-5s\n",s.getPlotId(),s.getPlotType(),s.getPlotShape(),
						s.getType(),s.getPlotPrice(),s.getPlotArea(),(streets[i][j].isAvailable())?"A":"B");
			}
			System.out.println();
		}
		market.displayVerbose();
		System.out.println("\n\n--------------- Park Details ---------------\n");
		System.out.printf("%-13S %-10S %-10S\n","Park Name","Shape","Area");
		System.out.printf("%-13S %-10S %-10.2f\n\n",park.getParkName(),park.getParkShape(),park.getParkArea());
	}
	
	@Override
	public String toString()
	{
		StringBuilder s=new StringBuilder("-------------------- Block "+blockName+" --------------------\n");
		for(int i=0;i<streets.length;i++)
		{
			s.append("\n ----------------------- "+"Street "+(i+1)+" -----------------------\n");
			s.append("[A: Available | B: Booked] \n\n");
			s.append(String.format("%-8S :%-15S:%-13S:%-8s:%-12s:%-10s \n\n","Plot Id","Plot Type","Plot Shape",
				"Area (su)","Price (pkr)","Status"));
			for(int j=0;j<streets[i].length;j++)
			{
				s.append(streets[i][j]+"\n");
			}
		}
		s.append("\n");
		s.append(market.toString());
		s.append("\n\n--------------- Park Details ---------------\n\n");
		s.append(String.format("%-13S %-10S %-10S\n","Park Name","Shape","Area"));
		s.append(String.format("%-13S %-10S %-10.2f\n\n",park.getParkName(),park.getParkShape(),park.getParkArea()));
		return s.toString();
	}	
	
}
	