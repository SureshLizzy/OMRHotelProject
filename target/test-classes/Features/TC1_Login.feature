@Login
Feature: Verifying OMR Branch hotel login automation

  Scenario Outline: Verifying login with valid credentials
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Karthick"

    Examples: 
      | userName                | password     |
      | karthickboss4@gmail.com | Karthick@123 |

  Scenario Outline: Verifying login with valid credentials using ENTER key
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>" with Enter key
    Then User should verify success message after login "Welcome Karthick"

    Examples: 
      | userName                | password     |
      | karthickboss4@gmail.com | Karthick@123 |

  Scenario Outline: Verifying login with invalid credentials
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify error message after login "Invalid Login details or Your Password might have expired."

    Examples: 
      | userName                | password     |
      | karthickboss4@gmail.com | Karthick@321 |
