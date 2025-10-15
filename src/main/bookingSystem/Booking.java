package bookingSystem;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    WaitingList waitingList;
    Room room;
    User user;
    Printer printer;
    
    public Booking(User user, Room room, WaitingList waitingList, Printer printer) {
    	this.user= user;
    	this.room = room;
    	this.waitingList = waitingList;
        this.printer = printer;
    }
    
    public Booking(User user, Room room, WaitingList waitingList) {
    	this.user= user;
    	this.room = room;
    	this.waitingList = waitingList;
    }
    
    public Booking(User user) {
    	this.user= user;
    }
    
    public Booking() {
    	
    }
    
    public void setBooking(User user, int bookQuantity){
    	if(user==null) throw new NullPointerException();
    	if(waitingList==null) throw new NullPointerException();
    	 
    	String memberType = user.getMemberType();
        String name = user.getName();
        // to store the quantity of the room has been booked
        int tempVipRoom = 0;
        int tempDeluxeRoom = 0;
        int tempStandardRoom = 0;
        // to store the initial quantity of room before being modified
        int initialVipRoom = room.checkRoom("vip");
        int initialDeluxeRoom = room.checkRoom("deluxe");
        int initialStandardRoom = room.checkRoom("standard");
        // to store the room type has been booked
        ArrayList<String> roomType =  new ArrayList<>();
        
        if(memberType.equalsIgnoreCase("vip")){
            if (bookQuantity <=3 && bookQuantity >0){
                if (room.checkRoom("vip") + room.checkRoom("deluxe") + room.checkRoom("standard") >= bookQuantity) {
                    for (int i = 0; i < bookQuantity; i++) { 
                        // Check if there are available rooms for VIP booking
                        if (initialVipRoom - tempVipRoom> 0) {
                            tempVipRoom++;
                            roomType.add("vip");
                        } // If no VIP room available, check for deluxe room
                        else if (initialDeluxeRoom - tempDeluxeRoom> 0) {
                            tempDeluxeRoom++;
                            roomType.add("deluxe");
                        } // If no deluxe room available, check for standard room
                        else{
                            tempStandardRoom++;
                            roomType.add("standard");
                        }
                    }
                    // update the user's booking status once they book room successfully
                    user.setBookingStatus(true);
                    printer.printInfo(name, memberType, roomType);   
                }else{
                	// if the total quantity of room is not enough for booking, add user into waiting list
                	waitingList.addWaiting(user);
                }
            }else{
                throw new IllegalArgumentException("VIP can book at most three rooms at once.");
            }
        }
        else if (memberType.equalsIgnoreCase("member")){
            if (bookQuantity <= 2 && bookQuantity > 0){
            	// Check if the user have exclusive reward for booking VIP room
            	if (room.checkRoom("vip") + room.checkRoom("deluxe") + room.checkRoom("standard") >= bookQuantity && user.getExclReward()) {
            		if(room.checkRoom("deluxe") + room.checkRoom("standard") == 0 && bookQuantity == 2) {
                		waitingList.addWaiting(user);
                	}else {
	            		for (int i = 0; i < bookQuantity; i++) {
		            		// Check if there are available rooms for Deluxe booking
		                	if (initialDeluxeRoom - tempDeluxeRoom> 0) {
		                        tempDeluxeRoom++;
                                roomType.add("deluxe");
                                // If no deluxe room available, check for standard room
		                    } else if(initialStandardRoom-tempStandardRoom > 0){
		                        tempStandardRoom++;
                                roomType.add("standard");
		                    }
		                	 // If no deluxe and standard room available, check for vip room
		                    else if (initialVipRoom -tempVipRoom> 0) {
		                        tempVipRoom++;
		                        // once member book vip room, his exclusive reward is redeemed
		                        user.setExclReward(false);
                                roomType.add("vip");
		                    }
	            		}
                        user.setBookingStatus(true);
                        printer.printInfo(name, memberType, roomType);
                	}
            	}else if(!user.getExclReward() && room.checkRoom("deluxe") + room.checkRoom("standard") >= bookQuantity){
            		for (int i = 0; i < bookQuantity; i++) {
	            		// Check if there are available rooms for Deluxe booking
	                    if (initialDeluxeRoom-tempDeluxeRoom> 0) {
	                        tempDeluxeRoom++;
                            roomType.add("deluxe");
	                    // Check if there are available standard rooms
	                    } else if(initialStandardRoom-tempStandardRoom > 0){
	                        tempStandardRoom++;
                            roomType.add("standard");
	                    }
            		}
                    user.setBookingStatus(true);
                    printer.printInfo(name, memberType, roomType);
            	}// user do not have exclusive reward
            	else {
                    waitingList.addWaiting(user);
                }
            }else{
                throw new IllegalArgumentException("Member can book at most two rooms at once.");
            }
        }
        else if (memberType.equalsIgnoreCase("nonMember")){
            if (bookQuantity == 1) {
                // Check for standard room
                if (initialStandardRoom - tempStandardRoom>= bookQuantity) { 
                    tempStandardRoom++;
                    roomType.add("standard");
	                user.setBookingStatus(true);
	                printer.printInfo(name, memberType, roomType);
	                
                }else { 
                    // If no standard room available, add to waiting list
                    waitingList.addWaiting(user);
                }
            }else{
                throw new IllegalArgumentException("Non-member can only book one room at once.");
            }
        }
    }


    public void cancelBooking(User user, WaitingList waitingList) {
    	if(user == null)throw new NullPointerException("User is null.");
    	if(waitingList == null)throw new NullPointerException("Waiting List is null.");

    	List<String> wt = waitingList.getWaiting(user.getMemberType());
    	
        // check if the user already booked room
    	if(user.getBookingStatus()){
    		// check if user's booking status is true and is inside waiting list at the same time
    		if(wt.size() > 0 && wt.contains(user.getName())) {
    			throw new IllegalArgumentException("User can not book and be assigned into waiting list at the same time.");
        	}else {
        		user.setBookingStatus(false);
        		
        	}
    	
    	}else {
    		//check for user is inside waiting list
    		if(wt.size() > 0 && wt.contains(user.getName())) {
        		waitingList.removeWaiting(user.getMemberType(), user);
        	}else {
        		throw new IllegalArgumentException("User is not inside waiting list and has not booked any room yet.");
        	}
    	}    	
    }
}