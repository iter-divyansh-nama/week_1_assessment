package Week_1_Assessment;

import java.util.List;

public class TrainingReport {

    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void generateReport() {

        System.out.println("Trainee Details:");

        Trainee topPerformer = null;
        double highestScore = 0;

        for (Trainee trainee : trainees) {

            trainee.displayDetails();

            double score = trainee.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topPerformer = trainee;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer.getName() + " with a score of " + highestScore);
    }
}