Feature: Scenario Outline Example

  @outline
  Scenario Outline: 
    When I log in with "<username>" and "<password>"
    And I click the click button
    Then I validate that "<username>" is displayed
    And I print "<fullName>" on the screen

    Examples: 
      | username | password | fullName |
      | Ozzy     | ozzy123  | Oguzhan  |
      | maya     | maya1234 | Maya     |
      | leonardo | leo1234  | Leonardo |
