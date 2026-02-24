Feature: Dashboard operations

  @menu
  Scenario: Validate dashboard menu for admin user
    Given The user is logged in with valid credentials
    Then I want to validate the items on the left menu
      | Admin           |
      | PIM             |
      | My Info         |
      | Reports Catalog |
      | More            |
      | Maintenance     |
		