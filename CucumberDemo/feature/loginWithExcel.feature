Feature: Your Home Page navigation
 
  @smoke
Scenario: Data gathering for Savings page data driven
  Given user opens the application dd
  When user enters data from Excel dd <row_index>
  Then user should be able to navigate to Savings page after data gathering dd
  
  Examples: 
      | row_index |
      |         1 |
      |         2 |
      |         3 |
   

