public enum PlotType{
	RES_5_MARLA(4000000,"RES_5_MARLA"), RES_10_MARLA(7500000,"RES_10_MARLA"),
	RES_1_KANAL(140000000,"RES_1_KANAL"), COMM_SHOP(3000000,"COMM_SHOP"),
	COMM_OFFICE(5000000,"COMM_OFFICE"),PARKING(200000,"PARKING"),PARK(0,"PARK");
	double price;
	String type;
	PlotType(double price,String type)
	{
		this.price=price;
		this.type=type;
	}

	public double getPrice()
	{
		return this.price;
	}

	@Override
	public String toString()
	{
		return type;
	}
}