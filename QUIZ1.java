import java.util.Scanner;
class quiz1{
    final String questionText;
    final String options;
    final int correctOptionIndex;
    public quiz1(String questionText, String options, int correctOptionIndex){
        this.questionText=questionText;
        this.options=options;
        this.correctOptionIndex=correctOptionIndex;
    }
    public String getQuestionText(){
        return questionText;
    }
    public String getOptions(){
        return options;
    }
    public int getCorrectOptionIndex(){
        return correctOptionIndex;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int score=0;
        int userChoice;
        System.out.println("WELCOME TO THE MARVEL TRIVIA QUIZ\n");
        for(int i=0; i<4; i++){
            switch(i){
                case 0:
                    quiz1 q1=new quiz1("What is the real name of Iron Man?", "1. Tony Stark\n2. Steve Rogers\n3. Bruce Banner\n4. Peter Parker", 1);
                    System.out.println("Question 1: "+q1.getQuestionText());
                    System.out.println(q1.getOptions());
                    userChoice=sc.nextInt();
                    if(userChoice==q1.getCorrectOptionIndex()){
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! The correct answer was: "+q1.getCorrectOptionIndex()+". Tony Stark\n");
                    }
                    break;
                case 1:
                    quiz1 q2=new quiz1("What is the real name of Captain America?", "1. Tony Stark\n2. Steve Rogers\n3. Bruce Banner\n4. Peter Parker", 2);
                    System.out.println("Question 2: "+q2.getQuestionText());
                    System.out.println(q2.getOptions());
                    userChoice=sc.nextInt();
                    if(userChoice==q2.getCorrectOptionIndex()){
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! The correct answer was: "+q2.getCorrectOptionIndex()+". Steve Rogers\n");
                    }
                    break;
                case 2:
                    quiz1 q3 = new quiz1("What is the real name of Hulk?", "1. Tony Stark\n2. Steve Rogers\n3. Bruce Banner\n4. Peter Parker", 3);
                    System.out.println("Question 3: " + q3.getQuestionText());
                    System.out.println(q3.getOptions());
                    userChoice = sc.nextInt();
                    if (userChoice == q3.getCorrectOptionIndex()) {
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! The correct answer was: " + q3.getCorrectOptionIndex() + ". Bruce Banner\n");
                    }
                    break;

                case 3:
                    quiz1 q4 = new quiz1("What is the real name of Spider-Man?", "1. Tony Stark\n2. Steve Rogers\n3. Bruce Banner\n4. Peter Parker", 4);
                    System.out.println("Question 4: " + q4.getQuestionText());
                    System.out.println(q4.getOptions());
                    userChoice = sc.nextInt();
                    if (userChoice == q4.getCorrectOptionIndex()) {
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! The correct answer was: " + q4.getCorrectOptionIndex() + ". Peter Parker\n");
                    }
                    break;
            }
        }

        System.out.println("You scored " + score + " out of 4");
        if (score == 4) {
            System.out.println("Excellent! You are a true Marvel fan!");
        } else if (score == 3) {
            System.out.println("Great job! You know your Marvel characters well!");
        } else if (score == 2) {
            System.out.println("Not bad! You have some knowledge of Marvel characters.");   
        } else if (score == 1) {
            System.out.println("You need to brush up on your Marvel knowledge!");
        } else {
            System.out.println("You need to watch more Marvel movies!");
        }

        sc.close();
    }}

