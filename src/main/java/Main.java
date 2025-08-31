import console.MainMenuManager;
import services.UserService;
import utils.HibernateSessionFactoryUtil;

public class Main {
    public static void main(String[] args) {
        new MainMenuManager(new UserService()).start();
        HibernateSessionFactoryUtil.shutdown();
    }

}
