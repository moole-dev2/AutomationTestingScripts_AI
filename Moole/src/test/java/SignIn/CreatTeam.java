package SignIn;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utils.ConfigReader;
import java.time.Duration;
import java.util.Scanner;
import org.testng.annotations.Test;



public class CreatTeam {

    @Test
    public void CreatTeamTest() throws InterruptedException {

        //  ChromeOptions to use existing profile (so cookies/OTP sessions persist if needed)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\psiri\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Profile 1");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;


        try {
            // --- Step 1: Open Moole.ai and click Sign In ---
        	driver.get(ConfigReader.getProperty("baseUrl"));
            driver.manage().window().maximize();

            driver.get("https://moole.ai/auth/signin");

            try {
	            Thread.sleep(5000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

            // --- Step 2: Enter Email ---
            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")));
            emailField.sendKeys("moole.dev.2@gmail.com");

            WebElement signIn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@data-tour='signup-submit']")
                    )
            );

            signIn.click();

            System.out.println("Sign in button clicked");

            // --- Step 3: Wait for OTP manually ---
            System.out.println("Please enter your OTP manually in the browser, then press Enter here...");
            @SuppressWarnings("resource")
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            Thread.sleep(2000);
            
            // --- Step 4: Navigate directly to Integrations page ---
            driver.get("https://moole.ai/app/settings/project/integrations");
            Thread.sleep(5000);
            
      // Step 1: Click Teams icon
      WebElement teamsIcon = wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//img[@alt='Teams icon']")
      ));
      teamsIcon.click();
      try {
          Thread.sleep(5000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
      System.out.println("Clicked Teams icon");

      // Step 2: WAIT until "Create New Team" button is PRESENT in DOM
      WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(40));

      WebElement createTeamBtn = longWait.until(driver1 -> {
          try {
              WebElement el = driver1.findElement(By.xpath("//button[contains(.,'Create New Team')]"));
              return (el.isDisplayed()) ? el : null;
          } catch (Exception e) {
              return null;
          }
      });

      System.out.println("Create Team button FOUND");

      // Step 3: Scroll to button
      ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createTeamBtn);

      // Step 4: Click Create Team
      try {
          createTeamBtn.click();
      } catch (Exception e) {
          ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createTeamBtn);
      }
      try {
          Thread.sleep(3000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }

      System.out.println("Clicked Create Team button");
     
      // Step 5: Wait for input field
      WebElement teamInput = longWait.until(ExpectedConditions.visibilityOfElementLocated(
              By.xpath("//input[@id='name']")
      ));
      try {
          Thread.sleep(3000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
      
      System.out.println("Input field visible");

      // Step 6: Enter team name
      teamInput.clear();
      teamInput.sendKeys("Testing");
      try {
          Thread.sleep(3000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
      System.out.println("Entered team name");

      // Step 7: Click final Create Team button
      WebElement finalCreateBtn = longWait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//button[contains(.,'Create Team')]")
      ));

      try {
          finalCreateBtn.click();
      } catch (Exception e) {
          ((JavascriptExecutor) driver).executeScript("arguments[0].click();", finalCreateBtn);
      }

      System.out.println("TEAM CREATED SUCCESSFULLY!");
      
      WebElement actionsButton = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[starts-with(@aria-label,'Actions for ')]")
    	        )
    	);

    	actionsButton.click();

   /*   // 1. Click on the team name "Testing"
      WebElement teamName = wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//h2[contains(@class,'font-semibold') and text()='Testing']")
      ));
      teamName.click();

      // 2. Click on "Add Repository"
      WebElement addRepository = wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//span[text()='Add Repository']")
      ));
      addRepository.click();

      // 3. Click on "Add" button
      WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//button[@type='submit' and normalize-space()='Add']")
      ));
      addButton.click();
      System.out.println("ADDED THE REPOSITORY SUCCESSFULLY!");*/

      // =====================================================
      // DELETE REPOSITORY FROM TEAM
      // =====================================================

      Thread.sleep(4000);

      WebElement deleteButton = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[@role='menuitem' and contains(normalize-space(.),'Delete')]")
    	        )
    	);

    	deleteButton.click();

      System.out.println("Clicked Delete Repository Button");

      Thread.sleep(3000);
      
      WebElement cancelButton = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[@type='button' and normalize-space()='Cancel']")
    	        )
    	);

    	cancelButton.click();
          Thread.sleep(3000);

    	
    	 WebElement actionsButton1 = wait.until(
     	        ExpectedConditions.elementToBeClickable(
     	                By.xpath("//button[starts-with(@aria-label,'Actions for ')]")
     	        )
     	);

     	actionsButton1.click();
          Thread.sleep(3000);

     	
     	WebElement removeTeamButton = wait.until(
     	        ExpectedConditions.elementToBeClickable(
     	                By.xpath("//button[@role='menuitem' and .//span[normalize-space()='Remove Team']]")
     	        )
     	);

     	removeTeamButton.click();
        Thread.sleep(3000);

        WebElement cancelButton1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='button' and normalize-space()='Cancel']")
                )
        );

        cancelButton1.click();
          Thread.sleep(3000);

   	 WebElement actionsButton11 = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[starts-with(@aria-label,'Actions for ')]")
    	        )
    	);

    	actionsButton11.click();
    	
    	WebElement editTeamButton = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[@role='menuitem' and .//span[normalize-space()='Edit Team']]")
    	        )
    	);

    	editTeamButton.click();
    	
    	   WebElement teamInput1 = longWait.until(ExpectedConditions.visibilityOfElementLocated(
    	              By.xpath("//input[@id='name']")
    	      ));
    	      try {
    	          Thread.sleep(3000);
    	      } catch (InterruptedException e) {
    	          e.printStackTrace();
    	      }
    	      
    	      System.out.println("Input field visible");

    	      // Step 6: Enter team name
    	      teamInput1.clear();
    	      teamInput1.sendKeys("Test");
    	      try {
    	          Thread.sleep(3000);
    	      } catch (InterruptedException e) {
    	          e.printStackTrace();
    	      }
    	      System.out.println("Entered team name");
    	      
    	      WebElement saveButton = wait.until(
    	    	        ExpectedConditions.elementToBeClickable(
    	    	                By.xpath("//button[@type='submit' and normalize-space()='Save']")
    	    	        )
    	    	);

    	    	saveButton.click();
  	          Thread.sleep(3000);
  	          
  	     // Locate the Search teams input field
  	        By searchTeams = By.xpath("//input[@placeholder='Search teams']");

  	        WebElement searchInput = wait.until(
  	            ExpectedConditions.visibilityOfElementLocated(searchTeams)
  	        );

  	        // Enter "Testing"
  	        searchInput.clear();
  	        searchInput.sendKeys("Test");
  	        System.out.println("Entered: Testing");

  	        Thread.sleep(2000);

  	        // Clear the input
  	        searchInput.clear();
  	        System.out.println("Search field cleared");

  	        Thread.sleep(1000);

  	        // Enter "jjjj"
  	        searchInput.sendKeys("Testing");
  	        System.out.println("Entered: jjjj");

  	        Thread.sleep(2000);
  	        
  	   // Clear the input using Backspace
  	      searchInput.sendKeys(Keys.CONTROL, "a");
  	      searchInput.sendKeys(Keys.BACK_SPACE);

  	      System.out.println("Search field cleared using Backspace");
  	        
  	        WebElement actionsButton2 = wait.until(
  	    	        ExpectedConditions.elementToBeClickable(
  	    	                By.xpath("//button[starts-with(@aria-label,'Actions for ')]")
  	    	        )
  	    	);

  	    	actionsButton2.click();
	          Thread.sleep(3000);
	          WebElement deleteButton1 = wait.until(
	      	        ExpectedConditions.elementToBeClickable(
	      	                By.xpath("//button[@role='menuitem' and contains(normalize-space(.),'Delete')]")
	      	        )
	      	);

	      	deleteButton1.click();

	        System.out.println("Clicked Delete Repository Button");

	        Thread.sleep(3000);
	        
	        


  	          
   

      // Click Delete button
      WebElement deleteButton11 = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//button[@type='submit' and .//span[normalize-space()='Delete']]")
    	        )
    	);

    	deleteButton11.click();

      Thread.sleep(3000);
      
   // ================= CLICK ADD EXISTING TEAM =================
      By addExistingTeam = By.xpath(
          "//button[@type='button' and .//span[normalize-space()='Add Existing Team']]"
      );

      WebElement addTeamButton = wait.until(
          ExpectedConditions.elementToBeClickable(addExistingTeam)
      );

      js.executeScript("arguments[0].scrollIntoView({block:'center'});", addTeamButton);
      addTeamButton.click();

      System.out.println("Clicked Add Existing Team");

      Thread.sleep(1500);


      // ================= CLICK VIEW TEAMS =================
      By viewTeams = By.xpath(
          "//button[@type='button' and normalize-space()='View Teams']"
      );

      WebElement viewTeamsButton = wait.until(
          ExpectedConditions.elementToBeClickable(viewTeams)
      );

      viewTeamsButton.click();

      System.out.println("Clicked View Teams");

      Thread.sleep(2000);


      // ================= CLOSE POPUP =================
      By closePopup = By.xpath(
          "//button[@aria-label='Close popup']"
      );

      WebElement closeButton = wait.until(
          ExpectedConditions.elementToBeClickable(closePopup)
      );

      closeButton.click();

      System.out.println("Closed popup successfully");
      
   // ======================================
 /*  // BACK TO TEAMS PAGE
   // ======================================

   WebElement teamsBreadcrumb = wait.until(
           ExpectedConditions.elementToBeClickable(
                   By.xpath("//a[@href='/app/project/list-teams']")
           )
   );

   ((JavascriptExecutor) driver).executeScript(
           "arguments[0].click();",
           teamsBreadcrumb
   );

   System.out.println("Navigated back to Teams page");

   Thread.sleep(3000);
   
		// ======================================
		// EDIT TEAM
		// ======================================
		
		// Wait for page to load completely
		Thread.sleep(5000);
		
		// Scroll down slightly
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,500)");
		
		Thread.sleep(2000);
		
		// Locate Edit Team element
		WebElement editTeam = wait.until(
		        ExpectedConditions.presenceOfElementLocated(
		                By.xpath("//div[@aria-label='Edit Team']")
		        )
		);
		
		// Scroll element into view
		((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        editTeam
		);
		
		Thread.sleep(2000);
		
		// Click using JavaScript
		((JavascriptExecutor) driver).executeScript(
		        "arguments[0].click();",
		        editTeam
		);
		
		System.out.println("Clicked Edit Team");
		
		Thread.sleep(3000);
		
		// Team Name Input
		
		WebElement teamNameInput = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//input[@id='name']")
		        )
		);
		
		teamNameInput.clear();
		teamNameInput.sendKeys("Test");
		
		System.out.println("Updated Team Name");
		
		Thread.sleep(2000);
		
		// Save Changes
		
		WebElement saveChangesBtn = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//button[contains(.,'Save Changes')]")
		        )
		);
		
		((JavascriptExecutor) driver).executeScript(
		        "arguments[0].click();",
		        saveChangesBtn
		);
		
		System.out.println("Saved Team Changes");
		
		Thread.sleep(4000);
		
		
		//======================================
		//REMOVE TEAM -> CANCEL
		//======================================
		
		Thread.sleep(3000);
		
		WebElement removeTeam = wait.until(
		     ExpectedConditions.presenceOfElementLocated(
		             By.xpath("//div[@aria-label='Remove Team']")
		     )
		);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].scrollIntoView({block:'center'});",
		     removeTeam
		);
		
		Thread.sleep(1000);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].click();",
		     removeTeam
		);
		
		System.out.println("Clicked Remove Team");
		
		Thread.sleep(3000);
		
		//Click Cancel
		
		WebElement cancelBtn = wait.until(
		     ExpectedConditions.elementToBeClickable(
		             By.xpath("//button[contains(text(),'Cancel')]")
		     )
		);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].click();",
		     cancelBtn
		);
		
		System.out.println("Clicked Cancel");
		
		Thread.sleep(3000);
		
		//======================================
		//DELETE TEAM
		//======================================
		
		WebElement deleteTeam = wait.until(
		     ExpectedConditions.presenceOfElementLocated(
		             By.xpath("//div[@aria-label='Delete Team']")
		     )
		);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].scrollIntoView({block:'center'});",
		     deleteTeam
		);
		
		Thread.sleep(1000);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].click();",
		     deleteTeam
		);
		
		System.out.println("Clicked Delete Team");
		
		Thread.sleep(3000);
		
		//Confirm Delete
		
		WebElement deleteBtn = wait.until(
		     ExpectedConditions.elementToBeClickable(
		             By.xpath("//button[contains(text(),'Delete')]")
		     )
		);
		
		((JavascriptExecutor) driver).executeScript(
		     "arguments[0].click();",
		     deleteBtn
		);
		
		System.out.println("Team Deleted Successfully");
		
		Thread.sleep(5000);*/
      
      



      } catch (Exception e) {
            e.printStackTrace();
        } finally {
           driver.quit();
        }
    }
}
