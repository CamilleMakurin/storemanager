## DESCRIPTION

Functional tests for storemanager server application based on cucumber.

## HOW TO RUN TESTS

1. Start server application.
2. Execute RunCucumberTest from Intellij Idea

OR just run command from terminal:

`
./gradlew functional-tests:runCucumberTests      THIS BITCH DOESNT WORK :(
`

## SHORT CUCUMBER TUTORIAL

Cucumber is a library that allows us to write test scenarios in natural human language.
Scenarios are written in .feature files.
Each test scenario is split into
steps. Each step is started with a keywords 'Given', 'When', 'Then' and 'And'. For example:

- Given user is logged in with username "testUser1" and with password "testUser1Pswrd"\
- When shopping list is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"\
- Then shopping list with status "ACTIVE" is created with products as map

After writing a scenario we have to write an implementation to each scenario step (called 'Glue' (wtf?)). 
Step implementations are located in SomethingSteps.java files and are simply a methods of a class.
Humanreadable scenario step text and actual java method are linked by using @Given, @When @Then annotations with value as
actual stept text represenation. Like so:

`
@Given("shopping list is requested from tags ")
public void createShoppingList() {
...
}
`
When tests are executed the engine reads text scenario steps and executes java methods linked to them.

Usually cucumber tests are used to write user or other application communication with server API so
steps usually contain code that sends requests to api and evaluate returned response. Therefor there should be  
running backend application instance.

Sometimes some data returned in one step is required in other step. To save step data TestContext object is used.
There we can save response from the step (for example this is used to pass user token to nexts steps after login).
On start of every scenario new TestContext object is created and can be accessed in a step by scenario name.





