package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabHomePage
{
    @FindBy(xpath = "//div[@class='app_logo']") private WebElement logo;
    public SwagLabHomePage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

   public String getSwagLabHomePageLogoText()
   {
       String actLogoText = logo.getText();
       return actLogoText;
   }
}
