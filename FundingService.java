package Project;

import java.time.LocalDate;
import java.util.*;

public class FundingService {
    private Map<String, Campaign> campaigns;
    private Map<String, User> users;

    public FundingService() {
        campaigns = new HashMap<>();
        users = new HashMap<>();
    }

    // Register a new user
    public void registerUser(User user) {
        users.put(user.getUserId(), user);
    }

    // Create Campaign by a creator
    public Campaign createCampaign(Creator creator, String title, double goalAmount, LocalDate deadline) {
        Campaign campaign = new Campaign(title, goalAmount, deadline);
        campaigns.put(campaign.getCampaignId(), campaign);
        System.out.println("Campaign created by " + creator.getName() + ": " + title);
        return campaign;
    }

    // Overloaded addPledge methods for backers
    public boolean addPledge(User backer, Campaign campaign, double amount) {
        return addPledge(backer, campaign, amount, "No Reward");
    }

    public boolean addPledge(User backer, Campaign campaign, double amount, String rewardTier) {
        if (backer.deductFromWallet(amount)) {
            Pledge pledge = new Pledge(backer, amount, rewardTier);
            campaign.addPledge(pledge);
            System.out.println(backer.getName() + " pledged $" + amount + " to " + campaign.getTitle() + " with reward: " + rewardTier);
            return true;
        } else {
            System.out.println(backer.getName() + " does not have enough funds to pledge $" + amount);
            return false;
        }
    }

    // Compute progress %
    public double getProgress(Campaign campaign) {
        return campaign.progress();
    }

    // Settle payouts or refunds (method overriding for flexible vs all-or-nothing campaigns)
    public void settle(Campaign campaign) {
        // Base settlement: All-or-nothing
        if (LocalDate.now().isBefore(campaign.getDeadline())) {
            System.out.println("Campaign is still active. Cannot settle yet.");
            return;
        }

        if (campaign.isGoalReached()) {
            campaign.setStatus("Successful");
            double total = campaign.getTotalPledged();
            // For demo, we won't track which creator owns campaign here, so just print payout
            System.out.printf("Campaign '%s' was successful! Payout amount: $%.2f\n", campaign.getTitle(), total);
        } else {
            campaign.setStatus("Failed");
            // Refund all backers
            for (Pledge pledge : campaign.getPledges()) {
                User backer = pledge.getBacker();
                backer.addToWallet(pledge.getAmount());
            }
            System.out.printf("Campaign '%s' failed to reach goal. All pledges refunded.\n", campaign.getTitle());
        }
    }

    // Flexible settlement (overridden method for flexible funding campaigns)
    public void settleFlexible(Campaign campaign) {
        if (LocalDate.now().isBefore(campaign.getDeadline())) {
            System.out.println("Campaign is still active. Cannot settle yet.");
            return;
        }
        campaign.setStatus("Successful");
        double total = campaign.getTotalPledged();
        System.out.printf("Flexible Campaign '%s' ended. Payout amount: $%.2f\n", campaign.getTitle(), total);
    }

    // Print top campaigns by funds raised
    public void printTopCampaigns(int topN) {
        System.out.println("Top " + topN + " Campaigns:");
        campaigns.values().stream()
                .sorted(Comparator.comparingDouble(Campaign::getTotalPledged).reversed())
                .limit(topN)
                .forEach(Campaign::displayCampaignInfo);
    }

    // Print backer contribution reports
    public void printBackerReport() {
        System.out.println("Backer Contributions Report:");
        Map<User, Double> backerTotals = new HashMap<>();
        for (Campaign campaign : campaigns.values()) {
            for (Pledge pledge : campaign.getPledges()) {
                backerTotals.put(pledge.getBacker(),
                        backerTotals.getOrDefault(pledge.getBacker(), 0.0) + pledge.getAmount());
            }
        }

        backerTotals.entrySet().stream()
                .sorted(Map.Entry.<User, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    User backer = entry.getKey();
                    System.out.printf("%s pledged total $%.2f\n", backer.getName(), entry.getValue());
                });
    }

    public User getUserById(String userId) {
        return users.get(userId);
    }

    public Campaign getCampaignById(String campaignId) {
        return campaigns.get(campaignId);
    }
}
