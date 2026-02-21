public class A19L5P7 {
    private static final String CORRECT    = "CORRECT";
    private static final String WRONG      = "WRONG";
    private static final String UNANSWERED = "UNANSWERED";

    public static void main(String[] args) {
        char[] correctAnswers = {'C', 'A', 'B', 'D', 'B', 'C', 'C', 'A'};

        if (args.length != 8) {
            System.out.println("Please provide exactly 8 answers as command line arguments.");
            System.out.println("Example: java QuizGrader C B B D B C A X");
            return;
        }

        int correctCount = 0;
        int wrongCount = 0;
        int unansweredCount = 0;

        System.out.println("QUESTION\tSUBMITTED ANS\tCORRECT ANS\tRESULT");

        for (int i = 0; i < 8; i++) {
            String submittedStr = args[i].trim().toUpperCase();
            char submitted = submittedStr.length() > 0 ? submittedStr.charAt(0) : ' ';

            char correct = correctAnswers[i];
            String result;

            if (submitted == 'X') {
                result = UNANSWERED;
                unansweredCount++;
            } else if (submitted == correct) {
                result = CORRECT;
                correctCount++;
            } else {
                result = WRONG;
                wrongCount++;
            }

            System.out.println((i + 1)+"\t"+submitted+"\t"+correct+"\t"+result);
        }

        System.out.println("No. of correct answers: " + correctCount);
        System.out.println("No. of wrong answers   : " + wrongCount);
        System.out.println("No of questions unanswered: " + unansweredCount);
    }
}