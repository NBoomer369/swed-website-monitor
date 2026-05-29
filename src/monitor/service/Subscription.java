package monitor.service;
import monitor.model.User;

public class Subscription implements Observer {
    private String subscriptionId;
    private String websiteUrl;
    private String preferredChannel;
    private User user;

    public Subscription(String subscriptionId, String websiteUrl, String preferredChannel, User user) {
        this.subscriptionId = websiteUrl;
        this.websiteUrl = websiteUrl;
        this.preferredChannel = preferredChannel;
        this.user = user;
    }

    @Override
    public void update(String websiteUrl) {

        System.out.println("[NOTIFICATION via " + preferredChannel + " to " + user.getName() + "]: "
                + websiteUrl + " has been changed!");
    }

    public String getWebsiteUrl() { return websiteUrl; }
}

