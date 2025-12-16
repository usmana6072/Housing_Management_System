
public class City{
	String name;
	Society socities[]=new Society[1];

	City(String name,String societyName)
	{
		this.name=name;
		socities[0]=new Society(societyName);
	}

	City(City s)
	{
		this.name=s.name;
		this.socities= new Society[s.socities.length];
		for(int i=0;i<s.socities.length;i++)
			this.socities[i]= new Society(s.socities[i]);
	
	}

	public void addSociety(String name)
	{
		Society temp[]=new Society[socities.length+1];
		for(int i=0;i<socities.length;i++)
			temp[i]=socities[i];
		temp[temp.length-1]=new Society(name);
		socities=temp;
	}

	public void addSociety(String name, int numBlock)
	{
		Society temp[]=new Society[socities.length+1];
		for(int i=0;i<socities.length;i++)
			temp[i]=socities[i];
		temp[temp.length-1]=new Society(name,numBlock);
		socities=temp;
	}

	public String getCityName()
	{
		return this.name;
	}
	
	public void setCityName(String name)
	{
		this.name=name;
	}

	public int getNumSociety()
	{
		return socities.length;
	}
	
	public String discoveryHelper()
	{
		for(int i=0;i<socities.length;i++)
			return ""+socities[i].name+" > "+socities[i].getFirstAvailableByType(PlotType.RES_1_KANAL);
		return null;
	}
	
	public String discoveryHelper(PlotType type)
	{
		for(int i=0;i<socities.length;i++)
			return ""+socities[i].name+" > "+socities[i].getFirstAvailableByType(type);
		return null;
	}

	public String discoveryHelper(PlotType type,int society)
	{
			return ""+socities[society-1].name+" > "+socities[society-1].getFirstAvailableByType(type);
	}

	public String discoveryHelper(PlotType type,String society)
	{
		for(int i=0;i<socities.length;i++)
			if(socities[i].name.equals(society))
				return socities[i].getFirstAvailableByType(type);
		System.out.println("Society not Found");
		return null;
	}

	public boolean bookPlot(String id,int society,int block)
	{
		return socities[society-1].bookPlot(id,block);
	}

	public boolean bookPlot(String id,String society,int block)
	{
		for(int i=0;i<socities.length;i++)
			if(socities[i].name.equals(society))
				return socities[i].bookPlot(id,block);
		System.out.println("Specified society not present");
		return false;
	}
	
	public boolean cancelPlot(String id,int society,int block)
	{
		return socities[society-1].cancelPlot(id,block);
	}

	public boolean cancelPlot(String id,String society,int block)
	{
		for(int i=0;i<socities.length;i++)
			if(socities[i].name.equals(society))
				return socities[i].cancelPlot(id,block);
		System.out.println("Specified society not present");
		return false;
	}

	public boolean bookShop(String id,int society,int block)
	{
		return socities[society-1].bookShop(id,block);
	}

	public boolean bookShop(String id,String society,int block)
	{
		for(int i=0;i<socities.length;i++)
			if(socities[i].name.equals(society))
				return socities[i].bookShop(id,block);
		System.out.println("Specified society not present");
		return false;
	}
	
	public boolean cancelShop(String id,int society,int block)
	{
		return socities[society-1].cancelShop(id,block);
	}

	public boolean cancelShop(String id,String society,int block)
	{
		for(int i=0;i<socities.length;i++)
			if(socities[i].name.equals(society))
				return socities[i].cancelShop(id,block);
		System.out.println("Specified society not present");
		return false;
	}

	public void displaySummary()
	{
		System.out.println("----------------------- "+name+" Summary-----------------------\n");
		for(int i=0;i<socities.length;i++)
			socities[i].displaySummary();
	}

	public void displaySummary(int society)
	{
		System.out.println("----------------------- "+name+" Summary-----------------------\n");
			socities[society].displaySummary();
	}
	public void displayLayout()
	{
		System.out.println("----------------------- "+name+" Layout-----------------------\n");
		for(int i=0;i<socities.length;i++)
			socities[i].displayLayout();
	}

	public void displayLayout(int society )
	{
		System.out.println("----------------------- "+name+" Layout-----------------------\n");
			socities[society].displayLayout();
	}
	public void displayVerbose()
	{
		System.out.println("----------------------- "+name+
					" Complete details -----------------------\n");
		for(int i=0;i<socities.length;i++)
			socities[i].displayVerbose();
	}
	
	public void displayVerbose(int society)
	{
		System.out.println("----------------------- "+name+
					" Complete details -----------------------\n");
			socities[society].displayVerbose();
	}
}
