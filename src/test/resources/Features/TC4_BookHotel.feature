@Book
Feature: Verifying OMR Branch book hotel Automation

  Scenario Outline: Verifying book hotel including GST with card type Visa and special request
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
      | cardName          | cardNumber       | nameOnCard   | month    | year | cvv |
      | Debit Visa        | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Amex        | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Debit Mastercard  | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Discover    | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Credit Visa       | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Credit Amex       | 5555555555552221 | Logakarthick | December | 2025 | 123 |
      | Credit Mastercard | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Credit Discover   | 5555555555552222 | Logakarthick | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName    | lastName | mobileNumber | email                   | gstRegNo   | gstRegName             | gstRegAddress | request       | cardType    |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | valet parking | Debit Card  |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | valet parking | Credit Card |

  Scenario Outline: Verifying book hotel including GST with card type Visa and without special request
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
    And User proceed the payment using "<cardType>"
      | cardName          | cardNumber       | nameOnCard   | month    | year | cvv |
      | Debit Visa        | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Amex        | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Debit Mastercard  | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Discover    | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Credit Visa       | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Credit Amex       | 5555555555552221 | Logakarthick | December | 2025 | 123 |
      | Credit Mastercard | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Credit Discover   | 5555555555552222 | Logakarthick | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName    | lastName | mobileNumber | email                   | gstRegNo   | gstRegName             | gstRegAddress | cardType    |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | Debit Card  |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | 9043592058 | Greens Tech OMR Branch | Thoraipakkam  | Credit Card |

  Scenario Outline: Verifying book hotel without GST with Debitcard type Visa and special request
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User accept hotel booking alert
    Then User should verify selected hotel name success message "Book Hotel"
    When User click myself radio button and add guest details  "<selectSalutation>","<firstName>","<lastName>","<mobileNumber>" and "<email>"
    And User click next button
    And User add special request "<request>" and click next
    And User proceed the payment using "<cardType>"
      | cardName         | cardNumber       | nameOnCard   | month    | year | cvv |
      | Debit Visa       | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Amex       | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Debit Mastercard | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Debit Discover   | 5555555555552222 | Logakarthick | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName    | lastName | mobileNumber | email                   | request       | cardType   |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | valet parking | Debit Card |

  Scenario Outline: Verifying book hotel without GST with creditcard type Visa and without special request
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User accept hotel booking alert
    Then User should verify selected hotel name success message "Book Hotel"
    When User click myself radio button and add guest details  "<selectSalutation>","<firstName>","<lastName>","<mobileNumber>" and "<email>"
    And User click next button
    And User proceed the payment using "<cardType>"
      | cardName          | cardNumber       | nameOnCard   | month    | year | cvv |
      | Credit Visa       | 5555555555552223 | Logakarthick | December | 2025 | 123 |
      | Credit Amex       | 5555555555552221 | Logakarthick | December | 2025 | 123 |
      | Credit Mastercard | 5555555555552222 | Logakarthick | December | 2025 | 123 |
      | Credit Discover   | 5555555555552222 | Logakarthick | December | 2025 | 123 |
    Then User should verify booking confirmed message "Booking is Confirmed" and save the generated order id
    And User should verify same hotel is booked

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren | selectSalutation | firstName    | lastName | mobileNumber | email                   | cardType    |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 | Mr.              | Logakarthick | M        |   8660348468 | karthickboss4@gmail.com | Credit Card |

  Scenario Outline: Verifying book hotel without entering guest details and verify error
    Given User is on OMR Branch hotel page
    When User login "<userName>","<password>"
    Then User should verify success message after login "Welcome Logakarthick"
    When User search hotels "<stateName>","<cityName>","<roomType>","<checkInDate>","<checkOutDate>","<noOfRoom>","<noOfAdult>" and "<noOfChildren>"
    Then User should verify after search hotel success message "Select Hotel"
    When User select first hotel name and save the hotel name and the price
    And User accept hotel booking alert
    Then User should verify selected hotel name success message "Book Hotel"
    When User should click next button without entering guest details
    Then User should verify all six guest details error message "Let us know for whom you are booking the hotel","Please select Salutation of the user","Please provide First Name of the user","Please provide Last Name of the user","Please provide Contact Number of the user to ease the communication (if required)" and "Please provide Email ID of the user to ease the communication (if required)"

    Examples: 
      | userName                | password     | stateName  | cityName | roomType | checkInDate | checkOutDate | noOfRoom | noOfAdult | noOfChildren |
      | karthickboss4@gmail.com | Karthick@123 | Tamil Nadu | Chennai  | Standard | 2023-05-30  | 2023-06-10   | 1-One    | 1-One     |            1 |
