
Feature: Verify all API successfully runs

@getBookStatus
 Scenario: Verify book status API
    Given add request payload
    When send "getBookStatus" request with http request
    Then the response is displayed with statuscode "200"
    And response contains status is "OK"
 
 @getListOfbooks
Scenario: Verify list of books api is successfully pass
    Given add request api payload with input query parameters "fiction" and "7"
    When send "getListOfbooks" request with http request
    Then  the response is displayed with statuscode "200"
    And validate the count of response list of books
 
 @getSingleBook
 Scenario: Verify single book api  successfully pass
    Given add request payload for single book api with query param "3"
    When send "getSingleBook" request with http request
    Then  the response is displayed with statuscode "200"
    
@postSubmitanOrder
Scenario: Verify Submit a book order api is successfully pass
    Given add request payload with request body for post request
    When send "postSubmitanOrder" request with http request
    Then the response is displayed with statuscode "201"
    And the response contains created and orderId

@deleteanOrder
Scenario: Verify delete orders api is successfully pass
    Given add request payload with pass orderId
    When send "deleteanOrder" request with http request
    Then the response is displayed with statuscode is "204"
    
