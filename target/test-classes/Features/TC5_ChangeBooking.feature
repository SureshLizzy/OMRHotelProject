@Change
Feature: Verifying OMR Branch change booking hotel Automation

  Scenario Outline: Verifying change book date using generated order id
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User accept hotel booking alert
    Then User should verify selected hotel name success message "Book Hotel"
    When User click myself radio button and add guest details  "<selectSalutation>","<firstName>","<lastName>","<mobileNumber>" and "<email>"
    And User add GST details "<gstRegNo>","<gstRegName>" and "<gstRegAddress>" and click next
    And User add special request "<request>" and click next
    And User proceed the payment using "<cardType>"
      | cardName         | cardNumber       | nameOnCard    | month    | year | cvv |
      | Debit Visa       | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Amex       | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Debit Mastercard | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Discover   | 5555555555552222 | Logakarthick | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User enter the generated order id
    Then User should verify same hotel is booked in bookings page
    And User should verify the same order id is present
    And User should verify the same price is present
    When User edit booking date "<editCheckInDate>"
    Then User should verify success message "Booking updated successfully" after updating

    Examples: 
      | userName                  | password   | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName     | lastName | mobileNumber | email                     | gstRegNo   | gstRegName             | gstRegAddress | request       | cardType   | editCheckInDate |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | valet parking | Debit Card | 2023-06-12      |

  Scenario Outline: Verifying change booking date using existing order id
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User enter the existing order id "<orderId>"
    And User edit booking date "<editCheckInDate>"
    Then User should verify success message "Booking updated successfully" after updating

    Examples: 
      | userName                  | password   | orderId    | editCheckInDate |
      | karthickboss4@gmail.com | Karthick@123 | NGMCJ62434 | 2023-06-12      |

  Scenario Outline: Verifying change booking date for first available booking detail
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User edit booking date "<editCheckInDate>" of first available order detail
    Then User should verify success message "Booking updated successfully" after updating

    Examples: 
      | userName                  | password   | editCheckInDate |
      | karthickboss4@gmail.com | Karthick@123 | 2023-06-12      |
