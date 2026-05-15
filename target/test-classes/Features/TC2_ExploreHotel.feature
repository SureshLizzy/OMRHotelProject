@Explore
Feature: Verifying OMR Branch explore hotel automation

  Scenario Outline: Enter all fields and verify select hotel
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |

  Scenario Outline: Enter only mandatory fields and verify select hotel
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels with only mandatory fields "<stateName>","<cityName>","<checkInDate>""<checkOutDate>","<noOfRoom>" and "<noOfAdult>"
    Then User should verify after search hotel success message "Select Hotel"

    Examples: 
      | userName                | password     | stateName  | cityName | checkInDate | checkOutDate | noOfRoom | noOfAdult |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |

  Scenario Outline: Without entering any fields click search and verify all six error message
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels without entering any fields
    Then User should verify all six error message "Please select state","Please select city","Please select Check-in date","Please select Check-out date","Please select no. of rooms" and "Please select no. of adults"

    Examples: 
      | userName                | password     |
      | karthickboss4@gmail.com | Karthick@123 |

  Scenario Outline: Enter all fields select hotel and verify all selected room type
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User search hotels with all room type "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    And User should verify same "<roomType>" filter is selected

    Examples: 
      | userName                | password     | stateName  | cityName | roomType                            | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard/Deluxe/Suite/Luxury/Studio | 2023-06-30  | 2023-06-10   | 1-One    | 1-One     |            1 |
