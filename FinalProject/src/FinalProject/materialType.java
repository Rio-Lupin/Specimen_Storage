package FinalProject;
import java.util.*;

public class materialType implements materialvol  {
private String slides;
private String ffpe;
private String blood;
private String frozenTissue;
private int selectedMaterial;
private String info;
private int volume;
Scanner input= new Scanner(System.in);

// this is to set the material types
public void setmaterial() {
	this.slides=slides;
	this.ffpe=ffpe;
	this.blood=blood;
	this.frozenTissue=frozenTissue;
}
//this will be the menu to choose the material type that will be entered
public int MaterialMenu() {

System.out.print("Choose Material Type \n"
		+"1. Slides \n"
		+"2. FFPE \n"
		+"3. Blood \n"
		+"4. Frozen Tissue \n");
int materialType=input.nextInt();
//error message in case wrong input entered
while(materialType>4 || materialType<=0) {
		String errormessage= errorchoice.errormessage();
		System.out.println(errormessage);
		materialType= input.nextInt();	
}
return materialType;
}
//this allows the user input info about the material
public void enterMaterialInfo(int materialType) {
	if (materialType<5 && materialType>0) {
		
		if(materialType==1) { 
			slides="Slides";
			selectedMaterial=1;
			materialInfo(selectedMaterial);	}
		
		if(materialType==2) {  
			ffpe="FFPE";
			selectedMaterial=2;
			materialInfo(selectedMaterial);
		}
		
		if(materialType==3) {  
			blood="Blood";
			selectedMaterial=3;
			materialInfo(selectedMaterial);
		}
		
		if(materialType==4) { 
			frozenTissue="Frozen Tissue";
			selectedMaterial=4;
			materialInfo(selectedMaterial);	
		}
		
	}
	}
//connects switch with specific class of material to enter information regarding material

public String materialInfo(int selectedMaterial) {
	if(selectedMaterial==1) {
		slides slides=new slides();
		info= slides.materialInfo();
	}
	if(selectedMaterial==2) {
		ffpe ffpe=new ffpe();
		info= ffpe.materialInfo();
	}
	if(selectedMaterial==3) {
		blood blood=new blood();
		info= blood.materialInfo();
	}
	if(selectedMaterial==4) {
		frozenTissue frozenTissue=new frozenTissue();
		info= frozenTissue.materialInfo();
	}
	return info;
	
}
//number of tubes or slides to be added
public int amount() {
	
	System.out.println("Enter amount of material:");
	int materialAmount=input.nextInt();
	return materialAmount;
		
}
//to override specific subclass and get volume of total tubes/slides
public int materialVolume(int materialAmount,int selectedMaterial) {
	if (selectedMaterial==1) {
		slides slides=new slides();
		volume=slides.materialVolume(materialAmount, selectedMaterial);
		 
	}
	if (selectedMaterial==2) {
		ffpe ffpe=new ffpe();
		volume=ffpe.materialVolume(materialAmount, selectedMaterial);
	}
	if (selectedMaterial==3) {
		blood blood=new blood();
		volume=blood.materialVolume(materialAmount, selectedMaterial);
	}
	if (selectedMaterial==4) {
		frozenTissue frozenTissue=new frozenTissue();
		volume=frozenTissue.materialVolume(materialAmount, selectedMaterial);
	}
	return volume;
}

}

