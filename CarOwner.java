
/**
 * The CarOwner class extends the Citizen class and also adds in vehicle registration info
 * 1) Declare the new class and extend Citizen which allows us to to inherit all of the feilds and the methods
 * 2) Create the instance variables
 * 3) Create no-arg constructor and initialize all the variables with default values
 * 4) Parameterize the constructor
 * 5) Create Getters and Setters for all the variables and then override the values 
 * 6) Set the output and format it
`* @Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version v1.2
 * @since 12/14/2025
 */

public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor sets the default values
     */
    public CarOwner()
    {
        // initialise instance variables
        super("No Name", "No Name");
        this.license = "Not Assigned";
        this.month = 0;
        this.year = 0;
    }

    /**
    * Constructs a CarOwner with full registration data.
    * @param inFirst first name
    * @param inLast last name
    * @param inLicense license plate
    * @param inMonth registration month
    * @param inYear registration year
    */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        this.license = inLicense;
        this.month = inMonth;
        this.year = inYear;
    }
    
    /** @return license */
    public String getLicense() 
    {
        return license;
    }
    
    /** @param inLicense sets license */
    public void setLicense(String inLicense)
    {
        this.license = inLicense;
    }
    
    /** @return month */
    public int getMonth() 
    {
        return month;
    }
    
    /** @param inMonth sets month */
    public void setMonth(int inMonth) 
    {
        this.month = inMonth;
    }
    
    /** @return year */
    public int getYear() 
    {
        return year;
    }
    
    /** @param inYear sets year */
    public void setYear(int inYear) 
    {
        this.year = inYear;
    }
    
    /**
    * Returns the registration info formatted.
    */
   @Override
    public String toString() 
    {
    return super.toString() + "\t" + license + "\t" + month + "/" + year;
    }
}