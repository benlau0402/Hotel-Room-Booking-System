package bookingSystem;
import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.awt.desktop.UserSessionEvent;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(JUnitParamsRunner.class)
public class TestWaitingList {
    WaitingList wl= new WaitingList();

    //TC01
    @Test
    @Parameters(method = "parametersForTestAddWaitingValid")
    public void testAddWaitingValid(String name, String memberType, boolean exclReward, int bookQuantity, int vip, int deluxe, int standard, String[] ER) {
    	User userMock = mock(User.class);
    	when(userMock.getName()).thenReturn(name);
    	when(userMock.getMemberType()).thenReturn(memberType);
    	
    	 Room roomMock = mock(Room.class);
         Printer printerMock = mock(Printer.class);

         when(userMock.getName()).thenReturn(name);
         when(userMock.getMemberType()).thenReturn(memberType);
         when(userMock.getExclReward()).thenReturn(exclReward);
         
         when(roomMock.checkRoom("vip")).thenReturn(vip);
         when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
         when(roomMock.checkRoom("standard")).thenReturn(standard);

         Booking booking = new Booking(userMock, roomMock, wl, printerMock);
         booking.setBooking(userMock, bookQuantity);
         
        String[] AR = wl.getWaiting(memberType).toArray(new String[0]);
        assertArrayEquals(ER, AR);
    }

    private Object[] parametersForTestAddWaitingValid(){
    	
        return new Object[]{
                new Object[]{"Jk", "vip", false, 3, 1, 1, 0, new String[]{"Jk"}},
                new Object[]{"Ben", "member", false, 2, 0, 1, 0, new String[]{"Ben"}},
                new Object[]{"felix", "nonMember", false, 1, 0, 0, 0, new String[]{"felix"}},
                new Object[]{"Ben", "member", true, 2, 2, 0, 0, new String[]{"Ben"}}
        };
    }

    //TC02
    @Test
    @Parameters(method="parametersForTestGetWaitingValid")
    public void testGetWaitingValid(String memberType, String name, String[] ER) {
    	User userMock = mock(User.class);
    	when(userMock.getName()).thenReturn(name);
    	when(userMock.getMemberType()).thenReturn(memberType);
        wl.addWaiting(userMock);
        String[] AR = wl.getWaiting(memberType).toArray(new String[0]);
        assertArrayEquals(ER, AR);
    }

    private Object[] parametersForTestGetWaitingValid(){
    	ReadFile.loadUsers();
    	
    	User user1 = ReadFile.users.get(0);
    	User user2 = ReadFile.users.get(1);
    	User user3 = ReadFile.users.get(3);
    	
        return new Object[]{
                new Object[]{user1.getMemberType(), user1.getName(), new String[]{"Jk"}},
                new Object[]{user2.getMemberType(), user2.getName(), new String[]{"ben"}},
                new Object[]{user3.getMemberType(), user3.getName(), new String[] {"felix"}}
        };
    }

    //TC03
    @Test
    @Parameters
    public void testGetWaitingInvalidMemberType(String memberType) {
        assertThrows(IllegalArgumentException.class, () -> wl.getWaiting(memberType));
    }
    
    private Object[] parametersForTestGetWaitingInvalidMemberType() {
    	return new Object[] {
    			new Object[] {null},
    			new Object[] {""},
    			new Object[] {"invalid"}
    	};
    }

    //TC04
    @Test
    @Parameters (method = "parametersForTestRemoveWaitingValid")
    public void testRemoveWaitingValid(String memberType, String name, String[] ER) {
    	User userMock = mock(User.class);
    	when(userMock.getName()).thenReturn(name);
    	when(userMock.getMemberType()).thenReturn(memberType);
        wl.addWaiting(userMock);
        wl.removeWaiting(memberType, userMock);
        String[] waitingList = wl.getWaiting(memberType).toArray(new String[0]);
        assertArrayEquals(ER, waitingList);
    }

    private Object[] parametersForTestRemoveWaitingValid(){
        return new Object[]{
                new Object[]{"vip", "Jk", new String[]{}},
                new Object[]{"member", "ben", new String[]{}},
                new Object[]{"nonMember", "felix", new String[]{}}
        };
    }

    //TC05
    @Test(expected=IllegalArgumentException.class)
    @Parameters({
            ", Ali",
            "null, Budi",
            "enzu,"
    })
    public void testRemoveWaitingInvalid(String memberType, String name) {
    	User userMock = mock(User.class);
    	when(userMock.getName()).thenReturn(name);
    	when(userMock.getMemberType()).thenReturn(memberType);
        wl.addWaiting(userMock);
        wl.removeWaiting(memberType, userMock);
    }
}
