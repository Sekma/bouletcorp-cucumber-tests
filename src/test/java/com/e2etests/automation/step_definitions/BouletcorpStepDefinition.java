package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.BouletcorpPage;
import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Etantdonné;
import io.cucumber.java.fr.Lorsque;

public class BouletcorpStepDefinition {
	
	private BouletcorpPage bouletcorpPage;
	private ConfigFileReader configFileReader;

	public BouletcorpStepDefinition() {
		this.bouletcorpPage = new BouletcorpPage();
		this.configFileReader = new ConfigFileReader();
	}

	@Etantdonné("je me rends sur le site bouletcorp {string}")
	public void jeMeRendsSurLeSiteBouletcorp(String url) {
		Setup.getDriver().get(configFileReader.getProperties(url));
	}
	@Lorsque("je clique sur A Propos")
	public void jeCliqueSurAPropos() {
		bouletcorpPage.clickOnAproposButton();
	}
	@Alors("la page a changé")
	public void laPageAChangé() {
		bouletcorpPage.checkUrlChanged();
	}
	@Alors("les widgets Octodon Twitch et Insta sont bien affichés")
	public void lesWidgetsOctodonTwitchEtInstaSontBienAffichés() {
		Boolean twitch = BouletcorpPage.twitchWidget.isDisplayed();
		Assert.assertTrue(twitch);
		
		Boolean octodon = BouletcorpPage.octodonWidget.isDisplayed();
		Assert.assertTrue(octodon);
		
		Boolean insta = BouletcorpPage.instaWidget.isDisplayed();
		Assert.assertTrue(insta);
	}



	

}
