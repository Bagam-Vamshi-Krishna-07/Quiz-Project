import java.util.*;
public class QuestionPaper {
    Question[] questions = new Question[5];
    Scanner in = new Scanner(System.in);
    public void createQuestions(){
        /* 
        //Quetions from admin
        for(int i = 0; i < 5; i++){
            int qid = in.nextInt();
            String Question = in.nextLine();
            String option1 = in.nextLine();
            String option2 = in.nextLine();
            String option3 = in.nextLine();
            String option4 = in.nextLine();
            String correctOption = in.nextLine();
            questions[i] = new Question(qid, Question, option1, option2, option3, option4, correctOption);
        }
        */

        questions[0] = new Question(1, "What is your Last name", "Vamshi", "Krishna", "Bagam", "Null", "2");
        questions[1] = new Question(2, "What is your First name", "Vamshi", "Krishna", "Bagam", "Null", "3");
        questions[2] = new Question(3, "What is your Middle name", "Vamshi", "Krishna", "Bagam", "Null", "1");
        questions[3] = new Question(4, "What is your Full name", "Vamshi", "Krishna", "Bagam", "Null", "4");
    }
    public void printQuestions(){
        createQuestions();
        int score = 0;
        for(int i = 0; i < 4; i++){
            System.out.println();
            System.out.println(questions[i].getQid()+ " " + questions[i].getQuestion());
            System.out.println(questions[i].getOption1());
            System.out.println(questions[i].getOption2());
            System.out.println(questions[i].getOption3());
            System.out.println(questions[i].getOption4());
            System.out.println("Enter correct option:(Only numbers like 1, 2, 3, 4)");
            String selectedOption = in.next();
            if(selectedOption.equals(questions[i].getCorrectOption())){
                score++;
            }
        }
        showScore(score);
    }
    public void showScore(int i){
        System.out.println("Your Score: " + i);
    }
}
