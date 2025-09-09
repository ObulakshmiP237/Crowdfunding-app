package Project;

import java.time.LocalDate;
import java.util.UUID;

public class Pledge {
    private String pledgeId;
    private User backer;
    private double amount;
    private String rewardTier;
    private LocalDate date;

    public Pledge(User backer, double amount, String rewardTier) {
        this.pledgeId = UUID.randomUUID().toString();
        this.backer = backer;
        this.amount = amount;
        this.rewardTier = rewardTier;
        this.date = LocalDate.now();
    }

    public Pledge(User backer, double amount) {
        this(backer, amount, "No Reward");
    }

    public String getPledgeId() {
        return pledgeId;
    }

    public User getBacker() {
        return backer;
    }

    public double getAmount() {
        return amount;
    }

    public String getRewardTier() {
        return rewardTier;
    }

    public LocalDate getDate() {
        return date;
    }
}
