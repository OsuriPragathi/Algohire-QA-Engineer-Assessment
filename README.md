# Selenium + Java + TestNG bonus tests

## Run
1. Install JDK 11+ and Maven.
2. Install Chrome. Selenium Manager resolves a compatible driver in supported environments.
3. Run: `mvn test`
4. The three tests cover public home-page load, rooms navigation, and rejection of invalid admin credentials.

## Notes
- The public practice site can change; verify title and selectors before submission.
- Set `ALGOhIRE_ADMIN_USER` and `ALGOhIRE_ADMIN_PASSWORD` to deliberately invalid test values before the admin negative test. Do not commit real credentials.
- The assessment says credentials must come from environment variables. The test is skipped unless both variables are present.
- These tests are starter automation and must be run locally; attach the actual test report and screenshots.
