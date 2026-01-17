package FinalProject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;


public class newPatientIdentifiers {
private String firstName;
private String lastName;
protected int MRN; //this will always be an 8 number identifier example: 00058965..10856955
private String MRNinput;
private int accessionNumber; //this will be a minimum 6 number identifier 
//first 4 numbers is the year and the next 2 is sequential starting with 0
//example: 202500,202501,202502.....2025150

//listing material info
private String slides="Slides";
private String ffpe= "FFPE";
private String blood= "Blood";
private String frozenTissue= "Frozen Tissue";
private String procedureDate;
protected String diagnosis;
private String location;
private String drawer;
private String materialOrigin;
private int materialAmount;
private int volume;
protected String selectedMaterialType;
//setting all material info
public void setMaterialtype() {
	this.slides=slides;
	this.ffpe=ffpe;
	this.blood=blood;
	this.frozenTissue=frozenTissue;
}
public void setmaterialInfo() {
	this.procedureDate=procedureDate;
	this.diagnosis=diagnosis;
	this.location=location;
	this.drawer=drawer;
	this.materialOrigin=materialOrigin;
}

public void setvolume() {
	this.volume=volume;
}
public void setMaterialAmount(int materialAmount) {
	this.materialAmount=materialAmount;
}
//getting all material info
public String getSelectedMaterialType() {
    return selectedMaterialType;
}
public String getmaterialOrigin() {
	return materialOrigin;
}
public String getname() {
	return firstName+ " "+lastName;
}
public int getmrn() {
	return MRN;
}
public String getprocedureDate() {
	return procedureDate;
}
public String getdiagnosis() {
	return diagnosis;
}
public String getlocation() {
	return location;
}
public String getdrawer() {
	return drawer;
}
//this will allow user to input various methods in this class
Scanner input= new Scanner(System.in);
//setting the name
public void setname(String firstName,String lastName) {
	this.firstName=firstName;
	this.lastName=lastName;
}
//setting the MRN
public void setMRN(int MRN) {
	this.MRN=MRN;
}
//user will input the name and this will combine the first and last name and return both
public String name() {
	System.out.println("Enter First Name: ");
	firstName=input.nextLine();
	System.out.println("Enter Last Name: ");
	lastName=input.nextLine();
	return firstName +" "+ lastName;
}
public String name(String name) {
	return name();
}
//this will allow user to input MRN and also make sure that it is 8 digits
public int getMRN() {
	while(true) {
	System.out.println("Enter an 8 digit Medical Record Number: ");
	MRNinput=input.nextLine();
	if(MRNinput.length() !=8) {
		System.out.println("Error: MRN must be exactly 8 digits");
		continue;
	}
	if(!MRNinput.matches("\\d+")) {
		System.out.println("Error: MRN must contain only digits");
		continue;
	}
	MRN=Integer.parseInt(MRNinput);
	
	return MRN;
	}
}
//this will be the method to start all methods in class MaterialType to enter material info
public void materialtypestart() {
	materialType materialtype=new materialType();
	int materialnum=materialtype.MaterialMenu();
	
	this.selectedMaterialType =materialtype.materialInfo(materialnum);
	this.materialAmount=materialtype.amount();
	setMaterialAmount(materialAmount);// store amount
	materialOrigin=getmaterialType(materialnum);
	volume=materialtype.materialVolume(materialAmount, materialnum);
	
	
	accessionNumbergenerator accession= new accessionNumbergenerator();
	System.out.println(accession.generateAccession());
	}

//this is to format the info on to the file
@Override
public String toString() {
	
	accessionNumbergenerator accession= new accessionNumbergenerator();
	
    
    
	return String.format("%-20s"+"%-20s"+"%-25s"+"%-40s"+"%-10s"+"%-10s"+"%-10s",
			firstName+" "+lastName,MRN,materialOrigin,selectedMaterialType,
			materialAmount,volume,accession.generateAccession());

		
	
}
//this is to get the specifc name of the number choosen by the user
 public String getmaterialType(int materialnum) {
	 if (materialnum==1) {
		 materialOrigin="Slides";
	 }
	 if (materialnum==2) {
		 materialOrigin="FFPE";
	 }
	 if (materialnum==3) {
		 materialOrigin="Blood";
	 }
	 if (materialnum==4) {
		 materialOrigin="Frozen Tissue";
		 
	 }
	 return materialOrigin;
 }
 //this is print the array info
 public String printArray(ArrayList<newPatientIdentifiers> patientList) {
	 accessionNumbergenerator accession= new accessionNumbergenerator(); 
	 for (int i = 0; i < patientList.size(); i++) {
	        System.out.println(patientList.get(i).toString()); // This will use the overridden toString() method of newPatientIdentifiers
	    }
	 return String.format("%-20s"+"%-20s"+"%-25s"+"%-40s"+"%-10s"+"%-10s"+"%-10s",
				firstName+" "+lastName,MRN,materialOrigin,selectedMaterialType,
				materialAmount,volume,accession.generateAccession());
 }
 //this will sort the arrayList by name
 public String sortName(ArrayList<newPatientIdentifiers> patientList) {
	 
	 Collections.sort(patientList,new Comparator<newPatientIdentifiers>() {
		 @Override
         public int compare(newPatientIdentifiers p1, newPatientIdentifiers p2) {
             // Compare the names of the two newPatientIdentifiers objects
             return p1.getname().compareTo(p2.getname()); // Use getName() to get the combined name
         }
	 });
	 StringBuilder sortedPatientsInfo = new StringBuilder();
     for (newPatientIdentifiers patient : patientList) {
         sortedPatientsInfo.append(patient.toString()).append("\n"); // Append the formatted string from toString()
     }
     return sortedPatientsInfo.toString();
 }
 //this will sort the array list by MRN
 public String sortMRN(ArrayList<newPatientIdentifiers> patientList) {
	 
	 Collections.sort(patientList,new Comparator<newPatientIdentifiers>() {
		 @Override
         public int compare(newPatientIdentifiers p3, newPatientIdentifiers p4) {
             // Compare the names of the two newPatientIdentifiers objects
             return Integer.compare(p3.getmrn(), p4.getmrn()); 
         }
	 });
	 StringBuilder sortedPatientsmrnInfo = new StringBuilder();
     for (newPatientIdentifiers patient : patientList) {
         sortedPatientsmrnInfo.append(patient.toString()).append("\n"); // Append the formatted string from toString()
     }
     
	return sortedPatientsmrnInfo.toString();
	 
 }
}
