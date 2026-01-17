package FinalProject;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class accessionNumbergenerator extends newPatientIdentifiers {
//this will be a minimum 6 number identifier 
//first 4 numbers is the year and the next 2 is sequential starting with 0
//example: 2025-00,2025-01,2025-02.....2025-150	

//this will generate sequential numbers after year
public static AtomicLong sequential= new AtomicLong(-1);
public static int currentYear=LocalDate.now().getYear();
String year;
String seqence;

//Activates loadsequence;
public accessionNumbergenerator() {
	
	loadSequence();
	

}
//this will save the current year and last sequence
public void saveSequence(){
	try(java.io.PrintWriter output = new java.io.PrintWriter("accessionSave.txt")){
        output.println(currentYear);
        output.println(sequential.get()); 
    } catch(IOException ex) {
        ex.printStackTrace(); 
}
}
//this will load the next sequence of numbers from the last generated accession number
private void loadSequence() {
	java.io.File file=new java.io.File("accessionsave.txt");
	if(file.exists()) {
		try(Scanner scanfile=new Scanner(file)){
			if (scanfile.hasNextLine()) {
                currentYear = Integer.parseInt(scanfile.nextLine());
            }
            if (scanfile.hasNextLine()) {
                sequential.set(Long.parseLong(scanfile.nextLine()));
            }
	}
		catch(Exception ex) {
			System.out.print("Error file not found");
		}
	}
}

// this will generate the accesion number 
public String generateAccession() {

	//this will generate the first 4 numbers as the year
	int yearNow = LocalDate.now().getYear();
	
	if(yearNow != currentYear) {
		sequential.set(-1); // Reset sequence to 0
        currentYear = yearNow; // Update the current year
	}
	year=String.valueOf(currentYear);
	seqence=String.format("%02d", sequential.incrementAndGet());
	saveSequence();//save the last sequence
	return year + "-" + seqence;

}
}

