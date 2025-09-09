package Project;

public class VIPBacker extends User {
    private String vipLevel;

    public VIPBacker(String name, String email, double wallet, String vipLevel) {
        super(name, email, "VIPBacker", wallet);
        this.vipLevel = vipLevel;
    }

    public String getVipLevel() {
        return vipLevel;
    }

    public void setVipLevel(String vipLevel) {
        this.vipLevel = vipLevel;
    }

    // Override displayUserInfo to show VIP info
    @Override
    public void displayUserInfo() {
        System.out.println(role + " (Level: " + vipLevel + "): " + name + " (Email: " + email + ")");
    }

    // VIP perks can be added here
}

