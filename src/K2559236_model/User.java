package K2559236_model;

public class User {

    private String userId;
    private String name;
    private String email;
    private String contact;
    private String membershipType; // Student / Staff / Guest

    public User(String userId, String name, String email, String contact, String membershipType) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.membershipType = membershipType;
    }
// GETTERS
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public String getMembershipType() { return membershipType; }

    // SETTERS (optional)
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setContact(String contact) { this.contact = contact; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

}
