package bookingSystem;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(value = Suite.class)
@SuiteClasses(value = {TestBooking.class,
		TestUser.class,
		TestWaitingList.class
})
public class TestSuite {

}