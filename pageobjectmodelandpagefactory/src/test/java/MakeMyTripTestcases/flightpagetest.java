package MakeMyTripTestcases;

import org.testng.annotations.Test;

import makemytripbase.BaseTest;
import makemytrippages.Homepage;

public class flightpagetest extends BaseTest {
	@Test
	public void searchFlight() {
		Homepage home = new Homepage();
		home.closePopup();
		home.selectflightMenu();
		home.selectRoundTriptMenu();
		home.enterDepartureCity();
		home.enterreturnCity();
		home.enterDepartureDate();
		home.enterReturnDate();
		home.searchbutton();
	}

}
