package FinalProject;
//This is an inventory management system for entering and tracking the location of biological samples for GU
//non-prostate team with in hospital research.

import java.io.File;
import java.util.*;
import java.util.ArrayList;
public class Main {

	public static void main(String[] args) {
		int mainMenuinput;
		String errormessage;
		
		//scanner for user in input their action
		Scanner input= new Scanner(System.in);
	
		//array list to store patient/material info
		ArrayList<newPatientIdentifiers> patientList = new ArrayList<>();
		//menu of options
		while(true) {
		System.out.print("\t Menu:\n"
				+"1. Add New Patient Material \n"
				+"2. Sort Entered Material by Name \n"
				+"3. Sort Entered Material by MRN \n"
				+"4. Print patients just entered\n"
				+"5. Print all Patients\n"
				+"6. Exit \n");
		try {
		mainMenuinput= input.nextInt();
		}
		//catch in case unavailable input is entered 
		catch(InputMismatchException exception){
			errormessage= errorchoice.errormessage();
			System.out.println(errormessage);
            input.next(); 
            continue;	
		}
		//This will be an exception message if an unavailable input is entered
		while(mainMenuinput>6|| mainMenuinput<=0) {
			errormessage= errorchoice.errormessage();
			System.out.println(errormessage);
			mainMenuinput= input.nextInt();
		}
		//this will direct to next menu based on users input
		switch(mainMenuinput) {
		//this will add a new patient and check if the patient already exists
			case 1:newPatientIdentifiers person=new newPatientIdentifiers();
					person.name(); // to enter name of patient
					person.getMRN();// to enter MRN of patient
					person.materialtypestart();// to select material being added 
					patientList.add(person);
					System.out.print("\n");
					new Main().materialFile(patientList);
					break;
		//this will sort the material based on name
			case 2:newPatientIdentifiers personname=new newPatientIdentifiers();
			String sortedPatientInfo = personname.sortName(patientList);
			System.out.println(sortedPatientInfo);
				break;
		//this will sort based on MRN
			case 3:newPatientIdentifiers personmrn=new newPatientIdentifiers();
			String sortedPatientmrnInfo = personmrn.sortName(patientList);
			System.out.println(sortedPatientmrnInfo);
				break;
		//this will print the arrayList
			case 4:newPatientIdentifiers personprint=new newPatientIdentifiers();
			personprint.printArray(patientList);
				break;
			case 5:printFile();
			break;
		//this will close the menu
			case 6:System.out.println("Exiting program. Goodbye!");
            	input.close(); 
            	return;
		
		}
		}
		}
	//this is to create the file all info will be held
	public void materialFile(ArrayList<newPatientIdentifiers> patientList) {
		try {
			java.io.File file=new java.io.File("PatientMaterialInventory.txt");
			java.io.FileWriter materialfw=new java.io.FileWriter(file,true);
			java.io.PrintWriter output=new java.io.PrintWriter(materialfw);
			
			
			if (!patientList.isEmpty()) {
				
                output.println(patientList.get(patientList.size() - 1).toString());
            }
			output.close();
			materialfw.close();
			System.out.println("Patient Information saved to file!");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
}
	//this will print the whole file with all patients entered
	public static void printFile() {
		String filepath="PatientMaterialInventory.txt";
		
		try (Scanner scanner=new Scanner(new File(filepath))){
			
			
			while(scanner.hasNextLine()) {
				String line=scanner.nextLine();
				System.out.println(line);
				scanner.hasNextLine();
			}
			
		}
		catch(Exception ex) {
			System.out.print("File not found");
		}
		
	}
	accessionNumbergenerator accession= new accessionNumbergenerator();
	// this is so new patient identifier class can over ride this 
		public String toString() {
			
			
			return "Patient Name \t"
				+"MRN \t"
				+"Accesion number \t"
				+"Material Type \t"
				+"Procedure Date \t"
				+"diagnosis \t"
				+"location\t"
				+"drawer \t"
				+"Material Amount \t"
				+"Material Volume \n"
				+"\t"
				+accession.generateAccession();
		}
}
