package Project;

import java.time.LocalDate;

public class CrowdfundAppMain {
    public static void main(String[] args) {
        FundingService fundingService = new FundingService();

        // Register Users
        Creator Obulakshmi = new Creator("Obulakshmi", "obulakshmi@gmaail.com", 0);
        User Gayatri = new User("Gayatri", "gayatri@gmail.com", "Backer", 500);
        VIPBacker Abarna = new VIPBacker("Abarna", "abarna@example.com", 1000, "Gold");

        fundingService.registerUser(Obulakshmi);
        fundingService.registerUser(Gayatri);
        fundingService.registerUser(Abarna);

        // Display users
        Obulakshmi.displayUserInfo();
        Gayatri.displayUserInfo();
        Abarna.displayUserInfo();

        // Obulakshmi creates a campaign (deadline 10 days from now)
        Campaign ecoCampaign = fundingService.createCampaign(Obulakshmi, "Save the Earth", 1000, LocalDate.now().plusDays(10));

        // Gayatri and Abarna pledge
        fundingService.addPledge(Gayatri, ecoCampaign, 200);
        fundingService.addPledge(Abarna, ecoCampaign, 300, "T-Shirt");

        // Show progress
        ecoCampaign.displayCampaignInfo();

        // Add more pledges
        fundingService.addPledge(Gayatri, ecoCampaign, 100, "Sticker");
        fundingService.addPledge(Abarna, ecoCampaign, 200);

        ecoCampaign.displayCampaignInfo();

        // Fast forward time simulation by setting deadline to yesterday
        ecoCampaign = new Campaign(ecoCampaign.getTitle(), ecoCampaign.getGoalAmount(), LocalDate.now().minusDays(1));
        fundingService.settle(ecoCampaign);  // This will refuse because it's a new object not in fundingService
        // So to simulate, let's manually set deadline of existing campaign (hack for demo)
        // Instead, let's settle manually for demo:

        // Directly call settle with original campaign and fudge deadline:
        // For demo, set deadline to past in the object:
        try {
            java.lang.reflect.Field deadlineField = Campaign.class.getDeclaredField("deadline");
            deadlineField.setAccessible(true);
            deadlineField.set(ecoCampaign, LocalDate.now().minusDays(1));
        } catch (Exception e) {
            e.printStackTrace();
        }

        fundingService.settle(ecoCampaign);

        // Print top campaigns
        fundingService.printTopCampaigns(5);

        // Print backer reports
        fundingService.printBackerReport();

        // Show wallets after settlement
        System.out.printf("Gayatri wallet after settlement: $%.2f\n", Gayatri.getWallet());
        System.out.printf("Abarna wallet after settlement: $%.2f\n", Abarna.getWallet());
        System.out.printf("Obulakshmi wallet after settlement: $%.2f\n", Obulakshmi.getWallet());

        // Add more tests as needed
    }
}
