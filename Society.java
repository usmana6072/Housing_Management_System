
public class Society{
	char letterName='A';
	String name;
	int numBlock=3;
	Block blocks[];
	
	Society(String name)
	{
		this.name=name;
		blocks=new Block[numBlock];
		for(int i=0;i<blocks.length;i++)
			blocks[i]=new Block(letterName++);
		numBlock++;
	}

	Society(String name,int num)
	{
		this.name=name;
		numBlock=num;
		for(int i=0;i<blocks.length;i++)
			blocks[i]=new Block(letterName++);
		numBlock++;
	}

	Society(Society s)
	{
		this.letterName=s.letterName;
		this.name=s.name;
		this.numBlock=s.numBlock;
		blocks=new Block[s.blocks.length];
		for(int i=0;i<s.blocks.length;i++)
			this.blocks[i]=new Block(s.blocks[i]);
	}

	public int getNumBlock()
	{
		return this.numBlock;
	}

	public void setSocietyName(String name)
	{
		this.name=name;
	}

	public String getSocietyName()
	{
		return name;
	}
	public String getFirstAvailableByType(PlotType type)
	{
		for(int i=0;i<blocks.length;i++)
			return "Block "+blocks[i].blockName+" > "+blocks[i].getFirstAvailableByType(type);
		return null;
	}

	public String getFirstAvailableByType(PlotType type,int block)
	{
			return "Block "+blocks[block-1].blockName+" > "+blocks[block-1].getFirstAvailableByType(type);
	}

	public boolean bookPlot(String id,int block)
	{
		return blocks[block-1].bookPlot(id);
	}

	public boolean cancelPlot(String id,int block)
	{
		return blocks[block-1].cancelPlot(id);
	}

	public boolean bookShop(String id,int block)
	{
		return blocks[block-1].bookShop(id);
	}
	
	public boolean cancelShop(String id,int block)
	{
		return blocks[block-1].bookShop(id);
	}
	
	public boolean bookPlot(String id,char block)
	{
		for(int i=0;i<blocks.length;i++)
			if(blocks[i].getBlockName().equals(String.valueOf(block)))
				return blocks[i].bookPlot(id);
		System.out.println("Block not found");
		return false;
	}

	public boolean cancelPlot(String id,char block)
	{
		for(int i=0;i<blocks.length;i++)
			if(blocks[i].getBlockName().equals(String.valueOf(block)))
				return blocks[i].cancelPlot(id);
		System.out.println("Block not found");
		return false;
	}

	public boolean bookShop(String id,char block)
	{
		for(int i=0;i<blocks.length;i++)
			if(blocks[i].getBlockName().equals(String.valueOf(block)))
				return blocks[i].bookShop(id);
		System.out.println("Block not found");
		return false;
	}
	
	public boolean cancelShop(String id,char block)
	{
		for(int i=0;i<blocks.length;i++)
			if(blocks[i].getBlockName().equals(String.valueOf(block)))
				return blocks[i].cancelShop(id);
		System.out.println("Block not found");
		return false;
	}

	public void addBlock(String name)
	{
		Block temp[]=new Block[blocks.length+1];
		for(int i=0;i<blocks.length;i++)
			temp[i]=blocks[i];
		temp[temp.length-1]=new Block(letterName++);
		blocks=temp;
		numBlock++;
	}
	
	public void displaySummary()
	{
		System.out.println("\n--------------- "+name+" ---------------\n");
		System.out.printf("%-11s %-11s %s \n\n","Block Name","Total Plot","Available Plot");
		for(int i=0;i<blocks.length;i++)
		{
			System.out.printf("%-11s %-11d %d \n",blocks[i].getBlockName(),blocks[i].getTotalPlot(),blocks[i].getAvailablePlot());
		}
	}
	public void displayLayout()
	{
		System.out.println("\n--------------- "+name+" ---------------\n");
		for(int i=0;i<blocks.length;i++)
		{
			blocks[i].displayLayout();
		}
	}
	
	public void displayVerbose()
	{
		System.out.println("\n--------------- "+name+" ---------------\n");
		for(int i=0;i<blocks.length;i++)
		{
			blocks[i].displayVerbose();
		}
	}

	@Override
	public String toString()
	{
		StringBuilder s=new StringBuilder("\n--------------- "+name+" ---------------\n\n");
		for(int i=0;i<blocks.length;i++)
			s.append(blocks[i].toString());
		return s.toString();
	}

}