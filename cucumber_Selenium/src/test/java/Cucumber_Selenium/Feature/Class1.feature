
@tag
Feature: Title of your feature
  I want to use this template for my feature file

  @tag2
  Scenario: Test Connectivity
    Given User launches Browser 
     Then User opens google
      And Searches for a <Keyword>
     When search results are avialable click on 2nd link
    Examples: 
      | Keyword  |
      | name1 |
