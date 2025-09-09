package Project;

public class Creator extends User {

    public Creator(String name, String email, double wallet) {
        super(name, email, "Creator", wallet);
    }

    // Creators might have extra features later
}
