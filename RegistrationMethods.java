import java.io.*;
import java.util.*;
/**
 * Registration methods prompts for input and output files that helps manage the vehicle registration data.
 * 1) Begins by declaring the class and the feilds that are being used
 * 2) Prompt the user for the input and output file paths using a scanner
 * 3) Get the arraysize so you can count the data lines in the given CSV file (skipping headers)
 * 4) Read the given file and fill the CarOwner array
 * 5) Prints message (appends) to the output file 
 * 6) Finds all car owners who's registration is over 12 months and flags 
 * 7) Flags users who's registration will expire
 * 8) Finally returns the output file path
`* @Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version v1.3
 * @since 12/14/2025
 */

public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Prompts the user for input and output file paths.
     */
    public void setFileNames() throws IOException
    {
       Scanner kb = new Scanner(System.in);
       File inFile;
       
       do 
        {
            System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            inputFileName = kb.nextLine();
            inFile = new File(inputFileName);
        } while (!inFile.exists());
        
        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = kb.nextLine();
    }
    
    /**
    * Counts number of data lines in input file.
    */
    public int getArraySize() throws IOException 
    {
        int count = 0;
        Scanner input = new Scanner(new File(inputFileName));
        if (input.hasNextLine()) input.nextLine();
        while (input.hasNextLine()) 
        {
            input.nextLine();
            count++;
        }
        input.close();
        return count;
    }
    /**
    * Populates array with CarOwner objects from csv.
    */
    public void processTextToArray(CarOwner[] inArray) throws IOException 
    {
        Scanner input = new Scanner(new File(inputFileName));
        int element = 0;
        input.nextLine();
        
        while (input.hasNextLine()) 
        {
            String line = input.nextLine();
            String[] parts = line.split(",");
            
            String last = parts[0];
            String first = parts[1];
            String license = parts[2];
            int month = Integer.parseInt(parts[3]);
            int year = Integer.parseInt(parts[4]);
            
            inArray[element++] = new CarOwner(first, last, license, month, year);
        }
        input.close();
    }
    
    /**
    * Prints array contents to output file.
    */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException 
    {
        PrintWriter out = new PrintWriter(new FileWriter(outputFileName, true));
        out.println(inMsg);
        for (CarOwner c : inArray) 
        {
            out.println(c);
        }
        out.println();
        out.close();
    }
    
    /**
    * Returns array of owners with expired registration (>12 months).
    */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) 
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;
        
        for (CarOwner c : inArray) 
        {
            int ownerMonths = c.getYear() * 12 + c.getMonth();
            if (totalMonths - ownerMonths > 12) count++;
        }


        CarOwner[] overdue = new CarOwner[count];
        int idx = 0;
        for (CarOwner c : inArray) {
            int ownerMonths = c.getYear() * 12 + c.getMonth();
            if (totalMonths - ownerMonths > 12) overdue[idx++] = c;
        }
        return overdue;
    }
    
    /**
    * Returns array of owners whose registration expires in 3 months or less.
    */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) 
    {
    int totalMonths = REG_YEAR * 12 + REG_MONTH;
    int count = 0;

    for (CarOwner c : inArray) 
    {
        int diff = totalMonths - (c.getYear() * 12 + c.getMonth());
        if (diff > 9 && diff <= 12) count++;
    }


    CarOwner[] almostDue = new CarOwner[count];
    int idx = 0;
    for (CarOwner c : inArray) 
    {
        int diff = totalMonths - (c.getYear() * 12 + c.getMonth());
        if (diff > 9 && diff <= 12) almostDue[idx++] = c;
    }
    return almostDue;
    }
    
    /** @return output file path */
    public String getOutputFileName() 
    {
    return outputFileName;
    }
}