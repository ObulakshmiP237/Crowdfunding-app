package Project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Campaign {
    private String campaignId;
    private String title;
    private double goalAmount;
    private LocalDate deadline;
    private String status; // "Active", "Successful", "Failed"
    private List<Pledge> pledges;

    public Campaign(String title, double goalAmount, LocalDate deadline) {
        this.campaignId = UUID.randomUUID().toString();
        this.title = title;
        this.goalAmount = goalAmount;
        this.deadline = deadline;
        this.status = "Active";
        this.pledges = new ArrayList<>();
    }

    // Getters and setters
    public String getCampaignId() {
        return campaignId;
    }

    public String getTitle() {
        return title;
    }

    public double getGoalAmount() {
        return goalAmount;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Pledge> getPledges() {
        return pledges;
    }

    public void addPledge(Pledge pledge) {
        if (status.equals("Active") && LocalDate.now().isBefore(deadline)) {
            pledges.add(pledge);
        }
    }

    public double getTotalPledged() {
        return pledges.stream().mapToDouble(Pledge::getAmount).sum();
    }

    public double progress() {
        return Math.min(100.0, (getTotalPledged() / goalAmount) * 100);
    }

    public boolean isGoalReached() {
        return getTotalPledged() >= goalAmount;
    }

    // To print campaign info
    public void displayCampaignInfo() {
        System.out.printf("Campaign: %s | Goal: %.2f | Raised: %.2f | Deadline: %s | Status: %s | Progress: %.2f%%\n",
                title, goalAmount, getTotalPledged(), deadline, status, progress());
    }
}
