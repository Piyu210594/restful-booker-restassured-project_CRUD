Feature: Booking Application

  As a user i want to test booking Application

  @sanity
  Scenario Outline: Verify CRUD operation of booking app
    Given Booking application is running
    When I create a new booking for given data firstname "<firstname>" lastname "<lastname>" totalprice "<totalprice>" depositpaid "<depositpaid>" additionalneeds "<additionalneeds>" with random checking checkout date
    Then I verify that the booking created successfully for person "<firstname>" and check the booking id
    And I update the existing booking with new information firstname "<firstname>" lastname "<lastname>" totalprice "<totalprice>" depositpaid "<depositpaid>" additionalneeds "<additionalneeds>"
    And I delete recently created booking for person "<firstname>"
    Then The booking is deleted successfully from the application
    Examples:
      | firstname | lastname  | totalprice | depositpaid | additionalneeds |
      | user1     | testing1  | 872        | true        | Wheel Chair     |
#      | user2     | testing2 | 401        | false       | Jain Food       |
