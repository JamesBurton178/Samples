//James Burton
public class Concert {
	
	//instance variables
	String bandName;
	int capacity;
	int numTicketsSoldByPhone;
	int numTicketsSoldAtVenue;
	double priceByPhone;
	double priceAtVenue;
	
	//default constructor
	public Concert()
	{
		bandName = "null";
		capacity = 0;
		numTicketsSoldByPhone = 0;
		numTicketsSoldAtVenue = 0;
		priceByPhone = 0;
		priceAtVenue = 0;
	}
	
	//parameterized constructors
	public Concert(String xBandName, int xCapacity, double xPriceByPhone, double xPriceAtVenue)
	{
		this.setBandName(xBandName);
		this.setCapacity(xCapacity);
		this.setPriceByPhone(xPriceByPhone);
		this.setPriceAtVenue(xPriceAtVenue);
	}
	
	public Concert(String xBandName, int xCapacity, int xNumTicketsSoldByPhone, int xNumTicketsSoldAtVenue, double xPriceByPhone, double xPriceAtVenue)
	{
		this.setBandName(xBandName);
		this.setCapacity(xCapacity);
		this.setNumTicketsSoldByPhone(xNumTicketsSoldByPhone);
		this.setNumTicketsSoldAtVenue(xNumTicketsSoldAtVenue);
		this.setPriceByPhone(xPriceByPhone);
		this.setPriceAtVenue(xPriceAtVenue);
	}
	
	//accessors
	public String getBandName()
	{
		return this.bandName;
	}
	public int getCapacity()
	{
		return this.capacity;
	}
	public int getNumTicketsSoldByPhone()
	{
		return this.numTicketsSoldByPhone;
	}
	public int getNumTicketsSoldAtVenue()
	{
		return this.numTicketsSoldAtVenue;
	}
	public double getPriceByPhone()
	{
		return this.priceByPhone;
	}
	public double getPriceAtVenue()
	{
		return this.priceAtVenue;
	}
	
	//mutators
	public void setBandName(String xBandName)
	{
		this.bandName = xBandName;
	}
	public void setCapacity(int xCapacity)
	{
		if(xCapacity > 0)
			this.capacity = xCapacity;
		else
			System.out.println("Invalid Value entered for capacity!");
	}
	public void setNumTicketsSoldByPhone(int xNumTicketsSoldByPhone)
	{
		if(xNumTicketsSoldByPhone >= 0)
		{
			this.numTicketsSoldByPhone = xNumTicketsSoldByPhone;
		}
		else
			System.out.println("Invalid Value entered for phone tickets!");
	}
	public void setNumTicketsSoldAtVenue(int xNumTicketsSoldAtVenue)
	{
		if(xNumTicketsSoldAtVenue >= 0)
			this.numTicketsSoldAtVenue = xNumTicketsSoldAtVenue;
		else
			System.out.println("Invalid Value entered for venue tickets!");
	}
	public void setPriceByPhone(double xPriceByPhone)
	{
		if(xPriceByPhone >= 0)
			this.priceByPhone = xPriceByPhone;
		else
			System.out.println("Invalid Value entered for phone ticket price!");
	}
	public void setPriceAtVenue(double xPriceAtVenue)
	{
		if(xPriceAtVenue >= 0)
			this.priceAtVenue = xPriceAtVenue;
		else
			System.out.println("Invalid Value entered for venue ticket price!");
	}
	
	public int totalNumberOfTicketsSold()
	{
		return this.numTicketsSoldByPhone + this.numTicketsSoldAtVenue;
	}
	public int ticketsRemaining()
	{
		return this.capacity - totalNumberOfTicketsSold();
	}
	public void buyTicketsAtVenue(int xVenueTickets)
	{
		this.numTicketsSoldAtVenue += xVenueTickets;
	}
	public void buyTicketsByPhone(int xPhoneTickets)
	{
		this.numTicketsSoldByPhone+= xPhoneTickets;
	}
	public double totalSales()
	{
		return (this.numTicketsSoldByPhone * this.priceByPhone) + (this.numTicketsSoldAtVenue * this.priceAtVenue);
	}
}
