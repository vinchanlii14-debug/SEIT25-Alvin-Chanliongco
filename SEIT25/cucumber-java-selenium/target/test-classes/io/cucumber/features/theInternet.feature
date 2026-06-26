Feature: The Internet
  This feature covers (some) Example pages on 'the-internet.herokuapp.com'

  @TEST_TI_0001
  Scenario: Homepage has a list of links to Expected examples
  Given the page under test is 'https://the-internet.herokuapp.com'
  And an example Home Page step
  When Checkbox page is clicked
  And User selects checkbox 2
  And User selects checkbox 1
  Then Checkbox 1 should be selected

 #@TEST_TI_0001
 #Scenario: Basic Auth allows validated access
 #  Given the page under test is 'https://the-internet.herokuapp.com'
 #  When  Home page is opened
 #  Then Basic Auth' is clicked
 #  And Valid credentials for user and pass is entered


# @TEST_TI_0002
# Scenario: Sortable Data Tables - Example 1 displays the expected 4 results
#   Given the page under test is 'https://the-internet.herokuapp.com'
#   When the 'Sortable Data Tables' page is opened
#   And Example 1 table should display 4 results