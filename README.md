ATM WITH CUSTOM EXCEPTIONS

Course: OOP with Java (1BCS302)
Project Type: Micro-Project
Assigned Statement Number: 59

1. Team Member Details

Name| USN| GitHub Username
Netravati Doddimani| 2BL25CS066| netraD2206

2. About the Project

The ATM with Custom Exceptions project is a simple banking application developed using Java. It allows users to perform basic ATM operations like checking balance and withdrawing money. It uses custom exceptions to handle insufficient funds and invalid amounts. This project helps understand Java programming and exception handling.

3. Problem Statement

Develop a simple ATM application using Java that allows users to check their account balance and withdraw money. The application should create and use two custom exceptions: "InsufficientFundsException" and "InvalidAmountException".

If a user tries to withdraw more money than the available balance, the program should display an insufficient funds message. If the user enters zero or a negative amount, it should display an invalid amount message.

4. OOP Concepts Used

Concept| File / Class| Description
Classes and Objects| "ATM.java" – ATM class| Used to create an ATM object and perform operations.
Encapsulation| "ATM.java" – ATM class| The balance variable is private and accessed through methods.
Custom Exception| "InsufficientFundsException.java"| Handles withdrawals greater than the available balance.
Custom Exception| "InvalidAmountException.java"| Handles zero or negative withdrawal amounts.
throw| "ATM.java" – withdraw()| Used to explicitly throw custom exceptions.
throws| "ATM.java" – withdraw()| Declares the exceptions that may occur in the method.
try-catch| "ATM.java" – main()| Handles exceptions and displays friendly messages.

5. Technologies Used

- Programming Language: Java
- JDK: Java Development Kit
- IDE: Visual Studio Code
- Version Control: Git
- Repository Hosting: GitHub

6. Project Structure

ATM-Java-Project/
│
├── src/
│   ├── ATM.java
│   ├── InsufficientFundsException.java
│   └── InvalidAmountException.java
│
├── output/
│   └── Output screenshots
│
├── report/
│   └── Micro-project report PDF
│
├── README.md
└── .gitignore

7. How to Compile and Run

Step 1: Open the project folder in the terminal.

Step 2: Compile the Java files.

javac src/*.java

Step 3: Run the program.

java -cp src ATM

Note: The main class is named "ATM", so the run command uses "ATM".

8. Sample Input and Expected Output

Example 1: Check Balance

Enter choice: 1
Balance: Rs. 5000.00

Example 2: Successful Withdrawal

Enter choice: 2
Enter amount: Rs. 1000
Withdrawal successful.
Balance: Rs. 4000.00

Example 3: Insufficient Funds

Enter choice: 2
Enter amount: Rs. 6000
Insufficient funds! Not enough balance.

Example 4: Invalid Amount

Enter choice: 2
Enter amount: Rs. 0
Invalid amount! Enter amount above zero.

9. Conclusion

This project demonstrates the use of custom exceptions in Java. It helps us understand how to handle invalid inputs and insufficient balance using "throw", "throws" and "try-catch". It also improves our understanding of object-oriented programming concepts such as classes, objects and encapsulation.

10. Author

Netravati Doddimani
USN: 2BL25CS066
GitHub: netrad-2206
