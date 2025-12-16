public enum PlotShape{
	RECTANGLE("RECTANGLE"), TRAPEZOID("TRAPEZOID"), L_SHAPE ("L_SHAPE");
	
	String shape;
	PlotShape(String shape)
	{
		this.shape=shape;
	}

	@Override
	public String toString()
	{
		return shape;
	}
}