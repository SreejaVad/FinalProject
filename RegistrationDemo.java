
/**
 * The Driver class for the DMV system with the given names 
 * @Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version v1.0
 * @since 12/14/2025
 */
public class RegistrationDemo
{
    public static void main(String[] args) throws Exception 
    {
        RegistrationMethods dmv = new RegistrationMethods();
        
        dmv.setFileNames();
        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);
        
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
        
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}