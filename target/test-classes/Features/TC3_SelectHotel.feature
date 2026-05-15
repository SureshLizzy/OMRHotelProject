@Select
Feature: Verifying OMR Branch search hotel automation

  Scenario Outline: Book hotel and verify book hotel upon accepting alert
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User accept hotel booking alert
    Then User should verify selected hotel name success message "Book Hotel"

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |

  Scenario Outline: Book hotel and verify navigating in the same page upon dismissing alert
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User dismiss hotel booking alert
    Then User should verify after search hotel success message "Select Hotel"

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |

  Scenario Outline: Verifying sorting price low to high
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User click price low to high radio button
    Then User should verify all hotels arranged in sorting order

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |

  Scenario Outline: Verifying sorting price high to low
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User click price high to low radio button
    Then User should verify all hotels arranged in descending order

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |

  Scenario Outline: Verifying selected room type is listed
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    And User should verify hotel name ends with same "<roomType>" filter is listed

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |
