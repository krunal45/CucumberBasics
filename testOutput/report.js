$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("/Users/krunal/eclipse-workspace/CucumberBasics/src/main/java/Features/login.feature");
formatter.feature({
  "line": 1,
  "name": "Free CRM Login feature",
  "description": "",
  "id": "free-crm-login-feature",
  "keyword": "Feature"
});
formatter.scenario({
  "line": 2,
  "name": "Login Test Scenario",
  "description": "",
  "id": "free-crm-login-feature;login-test-scenario",
  "type": "scenario",
  "keyword": "Scenario"
});
formatter.step({
  "line": 3,
  "name": "User is already in login page",
  "keyword": "Given "
});
formatter.step({
  "line": 4,
  "name": "Title of Login page is free CRM",
  "keyword": "When "
});
formatter.step({
  "line": 5,
  "name": "user enters \"krunal45\" \u0026 \"Test@123\"",
  "keyword": "Then "
});
formatter.step({
  "line": 6,
  "name": "user clicks on login Button",
  "keyword": "Then "
});
formatter.step({
  "line": 7,
  "name": "user is on home page",
  "keyword": "Then "
});
formatter.step({
  "line": 8,
  "name": "User closes the browser",
  "keyword": "Then "
});
formatter.match({
  "location": "LoginStepDefinition.user_is_in_login_page()"
});
formatter.result({
  "duration": 12077376393,
  "status": "passed"
});
formatter.match({
  "location": "LoginStepDefinition.title_of_loginPage_is_freeCRM()"
});
formatter.result({
  "duration": 14082026,
  "status": "passed"
});
formatter.match({
  "location": "LoginStepDefinition.user_enters_username_and_password()"
});
formatter.result({
  "duration": 866279117,
  "status": "passed"
});
formatter.match({
  "location": "LoginStepDefinition.user_clicks_on_login_Button()"
});
formatter.result({
  "duration": 237521555,
  "status": "passed"
});
formatter.match({
  "location": "LoginStepDefinition.user_is_On_Home_Page()"
});
formatter.result({
  "duration": 9801713,
  "status": "passed"
});
formatter.match({
  "location": "LoginStepDefinition.user_close_browser()"
});
formatter.result({
  "duration": 889333418,
  "status": "passed"
});
});