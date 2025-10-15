package bookingSystem;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class ReadFile {
	
	public static ArrayList<User> users = new ArrayList<>();

	public static void loadUsers() {
		ArrayList<String[]> lineReads = new ArrayList<String[]>();
		
		String fileName = "users.txt";
		Scanner inputStream = null;

		try {
			inputStream = new Scanner(new File(fileName));
		}

		catch (FileNotFoundException e) {
			System.out.println("Error opening the file " + fileName);
			System.exit(0);
		}

		while (inputStream.hasNextLine()) {
			String singleLine = inputStream.nextLine();
			String[] tokens = singleLine.split(",");
			lineReads.add(tokens);
		}

		for (String[] strArray : lineReads) {
			String name = strArray[0];
			String memberType = strArray[1];
			boolean exclReward;
			boolean bookingStatus;
			if(strArray[2].equalsIgnoreCase("true")){
				exclReward = true;
			}else{
				exclReward = false;
			}
			
			if(strArray[3].equalsIgnoreCase("true")){
				bookingStatus = true;
			}else{
				bookingStatus = false;
			}

			User user = new User(name, memberType, exclReward, bookingStatus);

			users.add(user);
		}

		inputStream.close();
	}
}
    
