package FinalProject;

public class ffpe extends materialType implements materialvol{// extended to material type and implemented to materialvol class for volume override method 
	String procedureDate;
	String diagnosis;
	String location;
	String drawer;
	final String materialOrigin="Resection stored in formalin";
	int number;
		public String materialInfo() {
			System.out.println(materialOrigin);
			while(true) {
				System.out.println("Enter date of Procedure(please enter as mm-dd-yyyy): ");
				procedureDate=input.nextLine();
					if(procedureDate.length() !=10) {//catch if input is wrong length
						System.out.println("Error: Procedure date must be exactly formatted as mm-dd-yyyy");
						continue;//restart while loop
					}
					if(!procedureDate.matches("\\d+\\d+-+\\d+\\d+-+\\d+\\d+\\d+\\d")) {// catch if input is not exactly the format
						System.out.println("Error: Procedure date must be exactly formatted as mm-dd-yyyy");
						continue;//restart while loop
					}
					break;
				}
				while(true) {
				System.out.println("Enter Diagnosis: ");
				System.out.println("Must be either Renal Cell Carcinoma, Urothelial Carcinoma or Adrenocortical Carcinoma");
				diagnosis=input.nextLine();
				//this will catch if the diagnosis input is not exactly the options and i chose not to have this case sensitive
				if(diagnosis.equalsIgnoreCase("Renal Cell Carcinoma") || diagnosis.equalsIgnoreCase("Urothelial Carcinoma") || diagnosis.equalsIgnoreCase("Adrenocortical Carcinoma")){
					break;
					}
				else {//error message if wrong input entered
					System.out.println("Error: Must be either Renal Cell Carcinoma, Urothelial Carcinoma or Adrenocortical Carcinoma");
					continue;//restart while loop
					}
				}
				while(true) {
				System.out.println("Location in facility: ");
				System.out.println("Must be either Ambient Room 3 or Ambient Room 4");
				location=input.nextLine();
				//this will catch if the diagnosis input is not exactly the options and i chose not to have this case sensitive
				if(location.equalsIgnoreCase("Ambient Room 3") || location.equalsIgnoreCase("Ambient Room 4")){
					break;
					}
				else {//error message if wrong input entered
					System.out.println("Error: Must be either Ambient Room 3 or Ambient Room 4");
					continue;//restart while loop
					}
				}
				while(true) {
					System.out.println("Please enter Drawer digit (drawers labeled 1-100): ");
					drawer=input.next();
					try {
			            number = Integer.parseInt(drawer); // to parse the string to an integer

			            if (number >= 1 && number <= 100) { // number is within the range 1-100
			                System.out.println(drawer);
			            } else {
			                System.out.println("Error: The number must be between 1 and 100.");
			                continue;//restart while loop
			            }
			        } catch (NumberFormatException e) {
			            System.out.println("Error: Invalid input. Please enter a whole number.");
			            continue;//restart while loop
			        }
					break;
			    }
			
			
				return 	String.format("%-30s"+"%-20s"+"%-30s"+"%-20s"+"%-10s",
						materialOrigin,procedureDate,diagnosis ,location,drawer);//formatted output
		} 

		// override methods that will produce the volume based on a patients choice of material and amount of material entered
		@Override
		public int materialVolume(int materialAmount, int selectedMaterial) {
			int volume= materialAmount*15;
			return volume;
		}
}
