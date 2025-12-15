
/**
 * The Citizen class represents an individual person with a first and last name
 * 1) First declare the class Citizen and create the variables being used
 * 2) Use constructor to create object and initialize the variables
 * 3) Parameterize the consturctor so that new names can be set based on the set parameters
 * 4) Create Getters and Setters for both the first and last name
 * 5) Return the first and last name combined with a space in between. 
`* @Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version v1.1
 * @since 12/14/2025
 */
public class Citizen
{
    private String firstName;
    private String lastName;

    /**
     * No-arg constructor that initializes first and last name to "No Name"
     */
    public Citizen()
    {
        // initialise firstName and lastName to "No Name"
        this.firstName = "No Name";
        this.lastName = "No Name";
    }

    /**
     * Constructs a Citizen based on the given first and last names
     *
     * @param inFirst first name
     * @param inLast last name
     */
    public Citizen(String inFirst, String inLast)
    {
        this.firstName = inFirst;
        this.lastName = inLast;
    }
    
    /** @return first name */
    public String getFirstName() 
    {
        return firstName;
    }
    
    /** @param inFirst sets first name */
    public void setFirstName(String inFirst) 
    {
        this.firstName = inFirst;
    }
    
    /** @return last name */
    public String getLastName() 
    {
        return lastName;
    }
    
    /** @param inLast sets last name */
    public void setLastName(String inLast) 
    {
        this.lastName = inLast;
    }
    
    /**
    * Returns firstName and lastName with a space.
    */
    
    @Override
    public String toString() 
    {
        return firstName + " " + lastName;
    }
    
}