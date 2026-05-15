@Cancel
Feature: Verifying OMR Branch cancel booking hotel Automation

  Scenario Outline: Verifying cancel booking using generated order id
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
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
      | Debit Visa       | 5555555555552222 | Naveenchander | December | 2025 | 123 |
      | Debit Amex       | 5555555555552223 | Naveenchander | December | 2025 | 123 |
      | Debit Mastercard | 5555555555552222 | Naveenchander | December | 2025 | 123 |
      | Debit Discover   | 5555555555552222 | Naveenchander | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User enter the generated order id
    Then User should verify same hotel is booked in bookings page
    And User should verify the same order id is present
    And User should verify the same price is present
    When User should cancel the booking of the particular order
    Then User should verify success message "Your booking cancelled successfully" after cancel order id

    Examples: 
      | userName                  | password   | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName     | lastName | mobileNumber | email                     | gstRegNo   | gstRegName             | gstRegAddress | request       | cardType   |
      | naveenchander12@gmail.com | Naveen@123 | Tamil Nadu | Chennai  | Standard | 2023-05-10  | 2023-05-18   | 1-One    | 1-One     |            1 | Mr.              | Naveenchander | M        |   8660348468 | naveenchander12@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | valet parking | Debit Card |

  Scenario Outline: Verifying cancel booking date using existing order id
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User enter the existing order id "<orderId>"
    And User should cancel the booking of the particular order
    Then User should verify success message "Your booking cancelled successfully" after cancel order id

    Examples: 
      | userName                  | password   | orderId    |
      | naveenchander12@gmail.com | Naveen@123 | NGMCJ62434 |

  Scenario Outline: Verifying cancel booking for first available booking detail
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
    When User navigate to my booking page
    Then User should verify success message "Bookings" after navigating to my bookings page
    When User should cancel the booking of first available booking detail
    Then User should verify success message "Your booking cancelled successfully" after cancel order id

    Examples: 
      | userName                  | password   |
      | naveenchander12@gmail.com | Naveen@123 |

  Scenario Outline: Verifying cancel booking using generated order id after modifying the date
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Naveenchander"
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
      | Debit Visa       | 5555555555552222 | Naveenchander | December | 2025 | 123 |
      | Debit Amex       | 5555555555552223 | Naveenchander | December | 2025 | 123 |
      | Debit Mastercard | 5555555555552222 | Naveenchander | December | 2025 | 123 |
      | Debit Discover   | 5555555555552222 | Naveenchander | December | 2025 | 123 |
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
    When User should cancel the booking of the particular order
    Then User should verify success message "Your booking cancelled successfully" after cancel order id

    Examples: 
      | userName                  | password   | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName     | lastName | mobileNumber | email                     | gstRegNo   | gstRegName             | gstRegAddress | request       | cardType   | editCheckInDate |
      | naveenchander12@gmail.com | Naveen@123 | Tamil Nadu | Chennai  | Standard | 2023-05-10  | 2023-05-18   | 1-One    | 1-One     |            1 | Mr.              | Naveenchander | M        |   8660348468 | naveenchander12@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | valet parking | Debit Card | 2023-06-12      |
