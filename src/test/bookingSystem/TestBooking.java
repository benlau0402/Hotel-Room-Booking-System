package bookingSystem;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static junitparams.JUnitParamsRunner.$;

@RunWith(JUnitParamsRunner.class)
public class TestBooking {

    //TC01
    @Test
    @Parameters(method="parametersForTestSetBookingValid")
    public void testSetBookingValid(String name, String memberType, boolean exclReward, boolean bookingStatus, int bookQuantity, int vip, int deluxe, int standard, boolean expectedExclReward, boolean expectedBookingStatus, ArrayList<String> roomType){
    	
        Room roomMock = mock(Room.class);
        WaitingList wMock = mock(WaitingList.class);
        Printer printerMock = mock(Printer.class);
        User userMock = mock(User.class);

        when(userMock.getName()).thenReturn(name);
        when(userMock.getMemberType()).thenReturn(memberType);
        when(userMock.getExclReward()).thenReturn(exclReward);
        when(userMock.getBookingStatus()).thenReturn(bookingStatus);
        
        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);

        Booking booking = new Booking(userMock, roomMock, wMock, printerMock);
        booking.setBooking(userMock, bookQuantity);
        // to check if the user is never being added into waiting list
        verify(wMock,never()).addWaiting(userMock);
        
        // to check if the printer is being invoked once
        verify(printerMock,times(1)).printInfo(userMock.getName(), userMock.getMemberType(), roomType);

        // to check if the set booking status is invoked
        verify(userMock,times(1)).setBookingStatus(expectedBookingStatus);
        if(memberType.equals("member") && exclReward == true && (deluxe + standard == 0)){
            // to check if the member's exclusive reward is redeemed
            verify(userMock,times(1)).setExclReward(expectedExclReward);
        }
            
    }

    private Object[] parametersForTestSetBookingValid() {
    	
    	return new Object[] {
                new Object[] {"Jk", "vip", false, false, 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
                new Object[] {"Jk", "vip", false, false, 1, 0, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {"Jk", "vip", false, false, 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {"Jk", "vip", false, false, 2, 2, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip"))},
                new Object[] {"Jk", "vip", false, false, 2, 0, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {"Jk", "vip", false, false, 2, 0, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {"Jk", "vip", false, false, 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe"))},
                new Object[] {"Jk", "vip", false, false, 2, 0, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {"Jk", "vip", false, false, 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("vip","standard"))},
                new Object[] {"Jk", "vip", false, false, 3, 3, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip","vip"))},
                new Object[] {"Jk", "vip", false, false, 3, 0, 3, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe","deluxe"))},
                new Object[] {"Jk", "vip", false, false, 3, 0, 0, 3, false, true, new ArrayList<String>(Arrays.asList("standard","standard","standard"))},
                new Object[] {"Jk", "vip", false, false, 3, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","deluxe"))},
                new Object[] {"Jk", "vip", false, false, 3, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("vip","standard","standard"))},
                new Object[] {"Jk", "vip", false, false, 3, 0, 1, 2, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard","standard"))},
                new Object[] {"Jk", "vip", false, false, 3, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","standard"))},
                new Object[] {"enzu", "member", false, false, 1, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {"enzu", "member", false, false, 1, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {"enzu", "member", false, false, 2, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {"enzu", "member", false, false, 2, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {"enzu", "member", false, false, 2, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {"ben", "member", true, false, 1, 0, 0, 1, true, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {"ben", "member", true, false, 1, 0, 1, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {"ben", "member", true, false, 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
                new Object[] {"ben", "member", true, false, 2, 0, 0, 2, true, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {"ben", "member", true, false, 2, 0, 2, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {"ben", "member", true, false, 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","vip"))},
                new Object[] {"ben", "member", true, false, 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard","vip"))},
                new Object[] {"ben", "member", true, false, 2, 0, 1, 1, true, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {"felix", "nonMember", false, false, 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))}
        };
    }

    //TC02
    @Test(expected=IllegalArgumentException.class)
    @Parameters(method="parametersFortestSetBookingInvalid")
    public void testSetBookingInvalid(String name, String memberType, boolean exclReward, boolean bookingStatus, int bookQuantity, int vip, int deluxe, int standard){

       Room roomMock = mock(Room.class);
       WaitingList wMock = mock(WaitingList.class);
       Printer printerMock = mock(Printer.class);
       User userMock = mock(User.class);

       when(userMock.getName()).thenReturn(name);
       when(userMock.getMemberType()).thenReturn(memberType);
       when(userMock.getExclReward()).thenReturn(exclReward);
       when(userMock.getBookingStatus()).thenReturn(bookingStatus);

       when(roomMock.checkRoom("vip")).thenReturn(vip);
       when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
       when(roomMock.checkRoom("standard")).thenReturn(standard);

       Booking booking = new Booking(userMock, roomMock, wMock, printerMock);
       booking.setBooking(userMock, bookQuantity);
   }

    private Object[] parametersFortestSetBookingInvalid() {
   	return new Object[] {
   			//when book quantity is exceeded than they can book
               new Object[] {"Jk", "vip", false, true, 4, 2, 1, 1},
               new Object[] {"Jk", "vip", false, true, 0, 2, 1, 1},
               new Object[] {"Jk", "vip", false, true, -1, 2, 1, 1},
               new Object[] {"enzu", "member", false, false, 3, 2, 1, 1},
               new Object[] {"enzu", "member", false, false, 0, 2, 1, 1},
               new Object[] {"enzu", "member", false, false, -1, 2, 1, 1},
               new Object[] {"felix", "nonMember", false, true, 2, 1, 0, 1},
               new Object[] {"felix", "nonMember", false, true, 0, 1, 0, 1},
               new Object[] {"felix", "nonMember", false, true, -1, 1, 0, 1},
               new Object[] {"Jk", "vip", false, true, null, 2, 1, 1},
               new Object[] {"enzu", "member", false, false, null, 2, 1, 1},
               new Object[] {"felix", "nonMember", false, true, null, 1, 0, 1}
       };
   }

    //TC03
 	// to check if the user's booking status correctly updated
    @Test
    @Parameters(method="parametersForTestCancelBookingValidV1")
    public void testCancelBookingValidV1(String name, String memberType, boolean exclReward, boolean bookingStatus, List<String> waitingList){

        User userMock = mock(User.class);

        when(userMock.getName()).thenReturn(name);
        when(userMock.getMemberType()).thenReturn(memberType);
        when(userMock.getExclReward()).thenReturn(exclReward);
        when(userMock.getBookingStatus()).thenReturn(bookingStatus);

        WaitingList wMock = mock(WaitingList.class);
        
        when(wMock.getWaiting(userMock.getMemberType())).thenReturn(waitingList);
        
        Booking booking = new Booking(userMock);

        booking.cancelBooking(userMock, wMock);
            
        if(bookingStatus){
            // Check if user's booking status is set to false
            verify(userMock).setBookingStatus(false);
        }else{

            verify(userMock,never()).setBookingStatus(anyBoolean());
            verify(userMock,never()).setExclReward(anyBoolean());
            // if user did not book room, check if he is removed from the waiting list
            verify(wMock).removeWaiting(memberType, userMock);
        }

    }

    private Object[] parametersForTestCancelBookingValidV1() {
   	return $ (
   			// when user is added into waiting list
   			$("enzu", "member", false, false, new ArrayList<String> (Arrays.asList("enzu"))),
   			$("Jk", "vip", false, false, new ArrayList<String> (Arrays.asList("Jk"))),
    		$("felix", "nonMember", false, false, new ArrayList<String> (Arrays.asList("felix"))),
   			// when user has booked rooms
   			$("enzu", "member", false, true, new ArrayList<String> ()),
   			$("Jk", "vip", false, true, new ArrayList<String> ()),
    		$("felix", "nonMember", false, true, new ArrayList<String> ())
   		);
          
   }

    //TC04
    // COMBINED WITH InvalidV1_V2
    @Test(expected=IllegalArgumentException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV1")
    public void testCancelBookingInvalidV1(String name, String memberType, boolean exclReward, boolean bookingStatus,  List<String> waitingList){

	   	User userMock = mock(User.class);

	   	when(userMock.getName()).thenReturn(name);
	   	when(userMock.getMemberType()).thenReturn(memberType);
	   	when(userMock.getExclReward()).thenReturn(exclReward);
	   	when(userMock.getBookingStatus()).thenReturn(bookingStatus);
	   
       	WaitingList wMock = mock(WaitingList.class);
       
	   	when(wMock.getWaiting(anyString())).thenReturn(waitingList);
	   	
	   	Booking booking = new Booking(userMock);
	
	   	booking.cancelBooking(userMock, wMock);

   }
   
    private Object[] parametersForTestCancelBookingInvalidV1() {
   	return $ (
   			//when the user is not in waiting list and did not book any room
   			$("ben", "member", true, false, new ArrayList<String> ()),
   			$("Jk", "vip", false, false, new ArrayList<String> ()),
    		$("felix", "nonMember", false, false, new ArrayList<String> ()),
    		// when user is inside waiting list and has booked room at the same time
   			$("enzu", "member", false, true, new ArrayList<String> (Arrays.asList("enzu"))),
   			$("ben", "member", true, true, new ArrayList<String> (Arrays.asList("ben"))),
            $("Jk", "vip", false, true, new ArrayList<String> (Arrays.asList("Jk"))),
            $("felix", "nonMember", false, true, new ArrayList<String> (Arrays.asList("felix")))
   		);
        
   }	
}
