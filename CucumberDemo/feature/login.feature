Feature: Your Home Page navigation

@sanity @regression @skipValidation
 Scenario: Data gathering for Your Home page
  Given user opens the application
  When user gathers province "Ontario"
  And user enters pincode "N6G0T8"
  And user clicks suggested address "1-1960 Dalmagarry Rd London ON N6G 0T8"
  And user selects coverage start date with month "2" and day "20"
  And user gathers Year Home Built "2017"
  And user gathers basement
  And user gathers roof replacement year "2022" and material "Concrete"
  And user gathers Home Based Business
  And user gathers High-value Items bikevalue "3000"
  And user performs validation
  Then user should be able to navigate to Savings page after data gathering

@smoke
Scenario Outline: Data gathering for Savings page
  Given user opens the application
  When user gathers province "Ontario"
  And user enters pincode "N6G0T8"
  And user clicks suggested address "1-1960 Dalmagarry Rd London ON N6G 0T8"
  And user selects coverage start date with month "2" and day "20"
  And user gathers Year Home Built "2017"
  And user gathers basement
  And user gathers roof replacement year "2022" and material "Concrete"
  And user gathers Home Based Business
  And user gathers High-value Items bikevalue "3000"
  And user performs validation
  And user should be able to navigate to Savings page after data gathering
  And the user gathers data for monitered systems
  And user gathers data for claims history claimname "<claimname>" and Year "<Year>" and Month "<Month>"
  And user gathers data for additional savings
  And user gathers group information
  Then user should be able to navigate to About You page after data gathering

Examples:
  | claimname        | Year | Month |
  | Windstorm & Hail | 2025 | Feb   |
  | Oil Damage       | 2024 | Mar   |
  

  
  @sanity
 Scenario Outline: Data gathering for About You page
  Given user opens the application
  When user gathers province "Ontario"
  And user enters pincode "N6G0T8"
  And user clicks suggested address "1-1960 Dalmagarry Rd London ON N6G 0T8"
  And user selects coverage start date with month "2" and day "20"
  And user gathers Year Home Built "2017"
  And user gathers basement
  And user gathers roof replacement year "2022" and material "Concrete"
  And user gathers Home Based Business
  And user gathers High-value Items bikevalue "3000"
  And user performs validation
  And user should be able to navigate to Savings page after data gathering
  And the user gathers data for monitered systems
  And user gathers data for claims history claimname "<claimname>" and Year "<Year>" and Month "<Month>"
  And user gathers data for additional savings
  And user gathers group information
  And user should be able to navigate to About You page after data gathering
  And user gathers data for all the pages under About You  Page
      | firstName | Krish |
      | lastName | Anju |
      | year | 1995 |
      | month | Jun |
      | day | 15 |
      | phone | 7059885679 |
      | email | maha.veerakumark@gmail.com |
  Then user should be able to see the quote generated after data gathering
  
  Examples:
  | claimname        | Year | Month |
  | Windstorm & Hail | 2025 | Feb   |
  
  

# How to pass parameter to a specific step ? - done
# How to skip a specific scenario ?
# How to skip a specific step ?
# DataTable Map ? - done
# How to perform data driven testing ?
# Scenario Outline - done







# Passing multiple paramaters to the step from the feature file
# Data driven testing with Scenario Outline - done
# Scenario Outline - Examples
# Run failures	
# Selenium Grid
# run featute through pom.xml




