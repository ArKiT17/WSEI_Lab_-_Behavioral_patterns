public class AccessPolicyManager {
    private static AccessPolicyManager instance;

    private String accessPolicy = "Default university access policy"; // Example configuration field

    private AccessPolicyManager() {}

    public static AccessPolicyManager getInstance() {
        if (instance == null) {
            instance = new AccessPolicyManager();
        }
        return instance;
    }

    public void setAccessPolicy(String accessPolicy) {
        this.accessPolicy = accessPolicy;
    }

    public void showAccessPolicy() {
        System.out.println(accessPolicy);
    }
}
