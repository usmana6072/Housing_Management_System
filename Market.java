
public class Market{
	private String name;
	private int numShop=12;
	private Plot [] shops;
	private double price;
	public int bookedShop=0;
	Market(String name)
	{
		shops=new Plot[numShop];
		this.name=name+" Market";
		this.price=30000;
		for(int i=0;i<shops.length;i++)
			shops[i]=new Plot(6,(i+1),PlotType.COMM_SHOP,PlotShape.RECTANGLE,10.3,12.5);
	}

	Market(Market s)
	{
		this.name=s.name;
		this.numShop=s.numShop;
		this.price=s.price;
		this.bookedShop=s.bookedShop;
		this.shops=new Plot[s.shops.length];
		for(int i=0;i<s.shops.length;i++)
			this.shops[i]=new Plot(s.shops[i]);
	}
	Market(String name,int numShop)
	{
		this.name=name+" Market";
		this.price=30000;
		if(numShop<=20)
			this.numShop=numShop;
		shops=new Plot[numShop];
		for(int i=0;i<shops.length;i++)
			shops[i]=new Plot(6,(i+1),PlotType.COMM_SHOP,PlotShape.RECTANGLE,10.3,12.5);
	}

	Market(String name,int numShop,double price)
	{
		this.price=price;
		this.name=name;
		if(numShop<=20)
			this.numShop=numShop;
		shops=new Plot[numShop];
		for(int i=0;i<shops.length;i++)
			shops[i]=new Plot(6,(i+1),PlotType.COMM_SHOP,PlotShape.RECTANGLE,10.3,12.5);
	}

	public void setMarketName(String name)
	{
		this.name=name;
	}

	public void setPrice(double price)
	{
		this.price=price;
	}

	public String getMarketName()
	{
		return this.name;
	}

	public int getNumShop()
	{
		return numShop;
	}

	public int getBookedShop()
	{
		return bookedShop;
	}

	public int getAvailableShop()
	{
		return (numShop-bookedShop);
	}

	public double getPrice()
	{
		return price;
	}

	public String getFirstAvailableShop()
	{
		for(int i=0;i<shops.length;i++)
			if(shops[i].isAvailable())
				return shops[i].getPlotId();
		System.out.println("Shop not found");
		return null;
	}

	public boolean bookShop(String id)
	{
		for(int i=0;i<shops.length;i++)
			if(shops[i].getPlotId().equals(id))
				if(shops[i].book())
				{
					bookedShop++;
					return true;
				}
		System.out.println("Shop not found");
		return false;
	}

	public boolean cancelShop(String id)
	{
		for(int i=0;i<shops.length;i++)
			if(shops[i].getPlotId().equals(id))
				if(shops[i].cancel())
				{
					bookedShop--;
					return true;
				}
		System.out.println("Shop not found");
		return false;
	}

	public void displayLayout()
	{
		System.out.println("\n----------------- "+name+" Layout ----------------- ");
		System.out.println("[ A: Available|B: Booked ]\n");
		for(int i=0;i<shops.length;i++)
		{
			for(int j=0;j<6;j++)
			{
				if(i>=shops.length)
					break;
				System.out.printf("[%7s : %2s] ",shops[i].getPlotId(),(shops[i].isAvailable())?"A":"B");
				i=(j==5)?i:++i;
			}
			System.out.println();
		}
		System.out.printf("[Total Shops: %d | Booked Shop: %d |Available Shop: %d ]\n",numShop,
				   bookedShop,(numShop-bookedShop));
	}

	public void displayVerbose()
	{
		System.out.println("----------------- "+name+" ----------------- ");
		System.out.println("[ A: Available|B: Booked ]\n");
		System.out.printf("%-8s %-10s %-12s %-5s \n\n","Shop Id","Shop Shape","Price(pkr)","Status");
		for(int i=0;i<shops.length;i++)
	      System.out.printf("%-8s %-10s %-12.2f %-5s\n",shops[i].getPlotId(),shops[i].getPlotShape(),getPrice(),
				(shops[i].isAvailable())?"A":"B");
		System.out.printf("[Total Shops: %d | Booked Shop: %d |Available Shop: %d ]",numShop,
				   bookedShop,(numShop-bookedShop));
	}

	@Override
	public String toString()
	{
		StringBuilder s=new StringBuilder("----------------- "+name+" -----------------\n ");
		s.append("[A: Available | B: Booked]\n\n");
		s.append(String.format("%-8s %-10s %-12s %-5s \n\n","Shop Id","Shop Shape","Price(pkr)","Status"));
		for(int i=0;i<shops.length;i++)
		s.append(String.format("%-8s %-10s %-12.2f %-5s\n",shops[i].getPlotId(),shops[i].getPlotShape(),getPrice(),
					(shops[i].isAvailable())?"A":"B"));
		s.append(String.format("[Total Shops: %d | Booked Shop: %d |Available Shop: %d ]",numShop,
				   bookedShop,(numShop-bookedShop)));
		return s.toString();
	}
}