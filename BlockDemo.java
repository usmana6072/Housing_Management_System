public class BlockDemo{
	public static void main(String [] args)
	{
		/*
		Block b1=new Block();
		Block b2=new Block();
		System.out.println(b1.getTotalPlot());
		System.out.println(b1.getTotalCornerPlot());
		b1.bookPlot("1-001");
		b1.bookShop("6-001");
		b1.displayLayout();
		b2.displayLayout();	

		Society s1=new Society("LDA 1");
		s1.bookPlot("1-001",1);
		s1.bookShop("6-001",'A');
		s1.displaySummary();
		s1.displayLayout();
		s1.displayVerbose();	*/

		City c=new City("Lahore","LDA 1");
		c.addSociety("LDA 2");
		c.bookPlot("1-001",1,1);
		c.bookPlot("1-002","LDA 1",1);
		c.bookShop("6-001",1,1);
		c.bookShop("6-002","LDA 1",1);
		c.displaySummary();
		c.displayLayout();

	}
}