package Admin;

import java.util.Date;

public class Timestamp {

	public static void main(String[] args) {
		
		
		Date date = new Date();
		String dateString = date.toString();
		String noSpaceDateString = dateString.replaceAll("\\s", "");
		String noSpaceAndnoColonDateString = noSpaceDateString.replaceAll("\\:", "");
		String emailWithTimeStamp = noSpaceAndnoColonDateString+"@gmail.com";
		String allLower = emailWithTimeStamp.toLowerCase();
		System.out.println(allLower);

	}

}
