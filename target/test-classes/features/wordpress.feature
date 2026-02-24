Feature: WordPress Website Testing

Scenario: Verify WordPress functionality

Given User launches WordPress website
Then Verify the title of the page
When User clicks on Get WordPress
Then Verify middle text
When User clicks on Photo Directory
And User searches for picture "nature"
Then Verify pictures are displayed