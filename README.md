# CS320-Repository
CS 320: Software Test, Automation, and Quality Assurance
This portfolio highlights my work developing and testing Java services for Grand Strand Systems. Project One focused on implementing requirements and verifying behavior with JUnit tests. Project Two examined my testing approach, the quality of the tests, and the lessons I learned.
Portfolio Artifacts
The course portfolio submission includes these artifacts:
- Contact.java
- ContactService.java
- ContactTest.java
- ContactServiceTest.java
- Project Two Summary and Reflections report

How can I ensure that my code, program, or software is functional and secure?

I can build confidence in my software by connecting each requirement to tests that check both successful operations and failures. In my contact service, I used JUnit tests to check field length limits, ten-digit phone numbers, duplicate IDs, and service operations. Boundary tests helped verify that values at the maximum length were accepted and values beyond that limit were rejected. I also checked that a rejected duplicate did not replace the original contact. These checks matter because an exception alone does not prove that stored data remains correct. Rerunning the tests after changes helps catch regressions, while coverage reports help identify code that has not been exercised. However, passing tests and high coverage do not guarantee security. For production software, I would also review access controls, protect sensitive information, and add security and integration testing appropriate to the application.


How do I interpret user needs and incorporate them into a program?

I interpret user needs by turning descriptions of expected behavior into specific, testable requirements. For the contact service, this meant identifying required fields, length limits, unique identifiers, and the information users could update. A phone number needed to contain exactly ten digits, but it also needed to preserve a leading zero. Storing it as a string supported that requirement. I then used these rules to guide both implementation and expected test results. When a requirement is unclear, such as whether an empty string should be allowed, I would ask for clarification instead of assuming the intended behavior. Keeping requirements connected to tests helps me evaluate the program against the user's needs and understand which tests must change when those needs change.

How do I approach designing software?

I approach software design by understanding the requirements first and dividing the program into components with clear responsibilities. In this project, the Contact class stored contact information and enforced field rules, while ContactService managed adding, deleting, and updating contacts by ID. Keeping these responsibilities separate made the behavior easier to understand and test. I used shared validation methods to reduce repeated checks and a fixed contact ID to protect each record's identity. I also considered failure paths, including invalid updates and duplicate records, when evaluating the design. As the software grows, I would continue using focused components, document important decisions, and add tests for defects before correcting them. My aviation quality assurance experience reinforces this approach: follow the requirements, verify the results, and address problems before they affect later work.
