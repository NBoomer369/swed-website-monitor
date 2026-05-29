import monitor.model.User;
import monitor.controller.MonitorController;

public class Main {
    public static void main(String[] args) {
        MonitorController controller = new MonitorController();

        User emBe = new User("U01", "Host_NB", "nb@germany.de");
        controller.createSubscription("SUB01", "https://google.com", "EMAIL", emBe);
        controller.createSubscription("SUB02", "https://github.com", "SLACK", emBe);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n===== CYCLE " + i + " =====");
            controller.startEmulation();
        }
    }
}