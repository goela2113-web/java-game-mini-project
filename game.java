import java.util.Scanner;

public class game {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 60 Minutes Timer
        long startTime = System.currentTimeMillis();
        long totalTime = 60 * 60 * 1000;

        // Questions
        String[] questions = {

                "1. Which keyword is used to inherit a class in Java?",
                "2. Which company developed Java?",
                "3. Which symbol is used to end a statement in Java?",
                "4. Which method is the entry point of Java program?",
                "5. Java is a ___ language.",
                "6. Which data type stores whole numbers?",
                "7. Which loop runs at least once?",
                "8. Which operator is used for comparison?",
                "9. Which package contains Scanner class?",
                "10. Which keyword creates an object?",

                "11. What does JVM stand for?",
                "12. Which keyword is used for inheritance?",
                "13. Which keyword stops a loop?",
                "14. Which access modifier is visible everywhere?",
                "15. Array indexing starts from?",
                "16. Which concept means many forms?",
                "17. Which keyword is used for constants?",
                "18. Which collection stores unique values?",
                "19. Which exception occurs when dividing by zero?",
                "20. Which loop is best when iterations are known?",

                "21. Which keyword refers to current object?",
                "22. Java supports ___ programming.",
                "23. Which method prints output?",
                "24. Which class is parent of all classes?",
                "25. Which keyword handles exceptions?",
                "26. Which operator represents logical AND?",
                "27. Which data type stores decimal values?",
                "28. Which keyword implements interface?",
                "29. Which method takes integer input?",
                "30. Which keyword skips current iteration?",

                "31. Which keyword is used for packages?",
                "32. Which memory stores objects?",
                "33. Which keyword is used for abstraction?",
                "34. Which collection stores key-value pairs?",
                "35. Which operator is used for addition?",
                "36. Which method converts String to int?",
                "37. Which keyword calls parent constructor?",
                "38. Which loop checks condition first?",
                "39. Which class is used for strings?",
                "40. Java source file extension is?"
        };

        // Options
        String[][] options = {

                {"A. implement", "B. extends", "C. import", "D. package"},
                {"A. Google", "B. Microsoft", "C. Sun Microsystems", "D. Apple"},
                {"A. :", "B. ;", "C. .", "D. ,"},
                {"A. start()", "B. run()", "C. main()", "D. init()"},
                {"A. machine", "B. low-level", "C. object-oriented", "D. assembly"},
                {"A. int", "B. float", "C. char", "D. boolean"},
                {"A. for", "B. while", "C. do-while", "D. if"},
                {"A. +", "B. =", "C. ==", "D. *"},
                {"A. java.io", "B. java.net", "C. java.util", "D. java.awt"},
                {"A. class", "B. object", "C. create", "D. new"},

                {"A. Java Variable Machine", "B. Java Virtual Machine", "C. Joint Virtual Machine", "D. Java Verified Machine"},
                {"A. extends", "B. implement", "C. import", "D. static"},
                {"A. continue", "B. stop", "C. break", "D. exit"},
                {"A. private", "B. protected", "C. default", "D. public"},
                {"A. 1", "B. 0", "C. -1", "D. 2"},
                {"A. Encapsulation", "B. Inheritance", "C. Polymorphism", "D. Abstraction"},
                {"A. static", "B. final", "C. const", "D. fixed"},
                {"A. List", "B. Queue", "C. Set", "D. Array"},
                {"A. IOException", "B. ArithmeticException", "C. ArrayException", "D. NullPointerException"},
                {"A. while", "B. do-while", "C. if", "D. for"},

                {"A. this", "B. super", "C. object", "D. current"},
                {"A. machine", "B. object-oriented", "C. scripting", "D. assembly"},
                {"A. print()", "B. println()", "C. System.out.println()", "D. Scanner()"},
                {"A. Main", "B. Parent", "C. Super", "D. Object"},
                {"A. try", "B. catch", "C. finally", "D. throw"},
                {"A. ||", "B. &&", "C. !", "D. =="},
                {"A. boolean", "B. char", "C. int", "D. float"},
                {"A. extends", "B. implements", "C. interface", "D. import"},
                {"A. next()", "B. nextLine()", "C. nextInt()", "D. inputInt()"},
                {"A. break", "B. continue", "C. stop", "D. skip"},

                {"A. import", "B. package", "C. include", "D. using"},
                {"A. stack", "B. cache", "C. heap", "D. CPU"},
                {"A. interface", "B. abstract", "C. extends", "D. final"},
                {"A. List", "B. Queue", "C. Set", "D. Map"},
                {"A. +", "B. -", "C. *", "D. /"},
                {"A. Integer.parseInt()", "B. parse()", "C. toInt()", "D. convert()"},
                {"A. this()", "B. parent()", "C. super()", "D. base()"},
                {"A. do-while", "B. while", "C. switch", "D. if"},
                {"A. Character", "B. Text", "C. String", "D. Words"},
                {"A. .class", "B. .java", "C. .js", "D. .exe"}
        };

        // Correct Answers
        char[] answers = {

                'B','C','B','C','C',
                'A','C','C','C','D',

                'B','A','C','D','B',
                'C','B','C','B','D',

                'A','B','C','D','A',
                'B','D','B','C','B',

                'B','C','B','D','A',
                'A','C','B','C','B'
        };

        int score = 0;

        System.out.println("======================================");
        System.out.println("         JAVA QUIZ GAME");
        System.out.println("======================================");
        System.out.println("Total Questions : 40");
        System.out.println("Time Limit      : 60 Minutes");
        System.out.println("======================================");

        // Quiz Loop
        for (int i = 0; i < questions.length; i++) {

            // Timer Check
            long currentTime = System.currentTimeMillis();

            if (currentTime - startTime >= totalTime) {
                System.out.println("\nTIME IS OVER!");
                break;
            }

            System.out.println("\n" + questions[i]);

            // Display Options
            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            char userAnswer;

            // Input Validation
            while (true) {

                System.out.print("Enter your answer (A/B/C/D): ");

                userAnswer = Character.toUpperCase(sc.next().charAt(0));

                if (userAnswer == 'A' || userAnswer == 'B' ||
                    userAnswer == 'C' || userAnswer == 'D') {
                    break;
                } else {
                    System.out.println("Invalid Option! Please enter only A, B, C or D.");
                }
            }

            // Answer Check
            if (userAnswer == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
                System.out.println("Correct Answer is: " + answers[i]);
            }
        }

        // Percentage
        double percentage = (score / 40.0) * 100;

        System.out.println("\n======================================");
        System.out.println("             QUIZ ENDED");
        System.out.println("======================================");

        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (40 - score));
        System.out.println("Percentage      : " + percentage + "%");

        // Grade System
        if (percentage == 100) {
            System.out.println("Grade : A+");
            System.out.println("Outstanding Performance!");
        }
        else if (percentage >= 90) {
            System.out.println("Grade : A");
            System.out.println("Excellent!");
        }
        else if (percentage >= 75) {
            System.out.println("Grade : B");
            System.out.println("Very Good!");
        }
        else if (percentage >= 60) {
            System.out.println("Grade : C");
            System.out.println("Good!");
        }
        else if (percentage >= 40) {
            System.out.println("Grade : D");
            System.out.println("Need More Practice!");
        }
        else {
            System.out.println("Grade : F");
            System.out.println("Failed!");
        }

        System.out.println("======================================");
        System.out.println("THANK YOU FOR PLAYING!");
        System.out.println("======================================");

        sc.close();
    }
}