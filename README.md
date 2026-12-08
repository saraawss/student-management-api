# Student Management API — SIT753 5.1P
Requires Java 17 and Maven 3.6.3+ for local execution.

Run `mvn clean test` then `mvn spring-boot:run`. Open http://localhost:8081/api/students.

## Jenkins
Replace YOUR_FULL_NAME in Jenkinsfile (and Jenkinsfile.maven if using it). Push this project to a Git repository. Create a Pipeline job, choose Pipeline script from SCM, Git, enter repository URL and branch (e.g. */main), and set script path to Jenkinsfile. Install Pipeline and Git plugins as needed. Build Now and copy actual console output.

Jenkinsfile is the assignment simulation; it does not require Maven or perform actual deployments. Jenkinsfile.maven optionally runs Maven builds and tests, with deployment and quality checks still simulated. For that variant, configure a Maven installation named Maven3 in Manage Jenkins > Tools, use a Unix/Linux agent with Java 17+ and Git, and set script path to Jenkinsfile.maven. For Windows agents replace sh with bat. Use a current supported patched Spring Boot release for production use; this example pins 3.5.0 for reproducibility.
