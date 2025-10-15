package bookingSystem;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;


@RunWith(JUnitParamsRunner.class)
public class HotelBookingSystemIntegrationTest {

    //TC01
    @Test
    @Parameters(method="parametersForTestSetBookingAndCancelBookingValid")
    public void testSetBookingAndCancelBookingValid(User user, int bookQuantity, int vip, int deluxe, int standard, boolean expectedExclRewardAfterBooking, boolean expectedBookingStatusAfterBooking, boolean expectedBookingStatusAfterCancel){

        Room roomMock = mock(Room.class);
        WaitingList waitingList = new WaitingList();
        Printer printerMock = mock(Printer.class);

        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);

        Booking booking = new Booking(user, roomMock, waitingList, printerMock);
        booking.setBooking(user, bookQuantity);
        
        // to check if the member's exclusive reward is redeemed
        assertEquals(expectedExclRewardAfterBooking, user.getExclReward());

        // to check if the user booking status is updated
        assertEquals(expectedBookingStatusAfterBooking, user.getBookingStatus());
        if(!user.getBookingStatus()){
        	// check if user is assigned into waiting list when room is not enough for his booking
        	assertTrue(waitingList.getWaiting(user.getMemberType()).contains(user.getName()));
        }
        	
        booking.cancelBooking(user, waitingList);
        
        // to check if the user booking status is updated
        assertEquals(expectedBookingStatusAfterCancel, user.getBookingStatus());
        
        // to ensure the user is not in waiting list after cancel booking
    	assertFalse(waitingList.getWaiting(user.getMemberType()).contains(user.getName()));

    }

    private Object[] parametersForTestSetBookingAndCancelBookingValid() {
    	return new Object[] {
            new Object[] {new User("Jk", "vip", false, false), 1, 1, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 1, 0, 1, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 1, 0, 0, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 2, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 0, 2, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 0, 0, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 1, 1, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 0, 1, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 2, 1, 0, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 3, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 0, 3, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 0, 0, 3, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 1, 2, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 1, 0, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 0, 1, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 1, 1, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 1, 1, 0, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 1, 1, 1, 0, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 0, 2, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 1, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 2, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 0, 1, true, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 1, 0, true, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 1, 0, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 0, 2, true, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 2, 0, true, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 1, 1, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 1, 0, 1, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 1, 1, true, true, false},
            new Object[] {new User("felix", "nonMember", false, false), 1, 0, 0, 1, false, true, false},
            //user is added into waiting list since the rooms are not enough INCOMPLETE
            new Object[] {new User("Jk", "vip", false, false), 3, 0, 1, 0, false, false, false},
            new Object[] {new User("Jk", "vip", false, false), 3, 1, 0, 1, false, false, false},
            new Object[] {new User("enzu", "member", false, false), 1, 0, 0, 0, false, false, false},
            new Object[] {new User("enzu", "member", false, false), 1, 1, 0, 0, false, false, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 0, 0, false, false, false},
            new Object[] {new User("enzu", "member", false, false), 2, 0, 0, 1, false, false, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 1, 0, false, false, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 0, 0, true, false, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 0, 0, true, false, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 0, 0, true, false, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 0, 1, true, false, false},
            new Object[] {new User("felix", "nonMember", false, false), 1, 0, 2, 0, false, false, false}
        };
    }

    //TC02
    @Test(expected=NullPointerException.class)
    @Parameters(method="parametersFortestSetBookingInvalidNull")
    public void testSetBookingInvalidNull(User user, int bookQuantity, int vip, int deluxe, int standard){
 
        Room roomMock = mock(Room.class);
        WaitingList waitingList = new WaitingList();
        Printer printerMock = mock(Printer.class);
 
        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);
 
        Booking booking = new Booking(user, roomMock, waitingList, printerMock);
        booking.setBooking(user, bookQuantity);
    }

    private Object[] parametersFortestSetBookingInvalidNull() {
        return new Object[] {
                new Object[] {null, 3, 1, 1, 1},
                new Object[] {null, 2, 1, 1, 1},
                new Object[] {null, 1, 1, 1, 1}
        };
    }

    //TC03
    @Test(expected=IllegalArgumentException.class)
    @Parameters(method="parametersFortestSetBookingInvalid")
    public void testSetBookingInvalid(int bookQuantity, int vip, int deluxe, int standard){
    	User user1 = new User("Jk","vip",false, false);
    	User user2 = new User("Jk","vip",false, false);
        Room roomMock = mock(Room.class);
        WaitingList waitingList = new WaitingList();
        Printer printerMock = mock(Printer.class);
 
        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);
 
        Booking booking = new Booking(user1, roomMock, waitingList, printerMock);
        booking.setBooking(user1, bookQuantity);
        booking.cancelBooking(user2, waitingList);
    }
 
    private Object[] parametersFortestSetBookingInvalid() {
        return new Object[] {
        		// when the user being passed to cancel booking is not same as the user who book the rooms
                new Object[] {3, 1, 1, 1}
        };
    }

    //TC04
    @Test(expected=NullPointerException.class)
    @Parameters(method="parameterForTestSetBookingAddWaitingListInvalidNull")
    public void testSetBookingAddWaitingListInvalidNull(int bookQuantity, WaitingList waitingList){
        User userMock = mock(User.class);
        Room roomMock = mock(Room.class);
        Printer printerMock = mock(Printer.class);
        
        Booking booking = new Booking(userMock,roomMock, waitingList, printerMock);
        booking.setBooking(userMock, bookQuantity);
      }

    private Object[] parameterForTestSetBookingAddWaitingListInvalidNull() {
        return new Object[] {
            new Object[] {3, null}
            };
    }

    //TC05
    @Test(expected=NullPointerException.class)
    @Parameters(method="parametersForTestCancelBookingInvalidNull")
    public void testCancelBookingInvalidNull(User user, WaitingList waitingList){
	   	
	   	Booking booking = new Booking(user,new Room(), waitingList, new Printer());
	
	   	booking.cancelBooking(user, waitingList);
	  	
	  }

    private Object[] parametersForTestCancelBookingInvalidNull() {
	  	return new Object[] {
	  		// Check if user or waiting list being passed is null
	  		new Object[] {null,new WaitingList()},
	  		new Object[] {new User("JK", "vip", false, false),null}
	  	};
	  }

    //TC06
 	@Test(expected=IllegalArgumentException.class)
    @Parameters(method="parametersForTestCancelBookingInvalidV2")
    public void testCancelBookingInvalidV2(String name, String memberType, boolean bookingStatus, int bookQuantity){
  		User user = new User(name, memberType, bookingStatus);
  		Room roomMock = mock(Room.class);
  		WaitingList waitingList = new WaitingList();
  		
  		when(roomMock.checkRoom(anyString())).thenReturn(4);
  		
    	Booking booking = new Booking(user, roomMock, waitingList, new Printer());

    	booking.setBooking(user, bookQuantity);
    	
        waitingList.addWaiting(user);

    	booking.cancelBooking(user, waitingList);
    }
    
    private Object[] parametersForTestCancelBookingInvalidV2() {
    	return new Object[] {
    		// user cant book room and in the waiting list at the same time
    		new Object[] {"ben", "vip", true, 1}	,
    		new Object[] {"ben1", "member", true, 2},
    		new Object[] {"ben2", "nonMember", true, 1}
    	};
    }
}