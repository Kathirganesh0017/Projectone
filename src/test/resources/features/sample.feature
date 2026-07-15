Feature: verify adaction login functionlity

  Scenario: veify the login application with given vaild creditails
    Given user is on adaction login page
    When user enter valid username and password
    And click on logic button
    Then user successfully logged in
    And user redirects to search hotel page