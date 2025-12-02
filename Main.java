import java.util.ArrayList;
import java.util.List;

interface EventListener {
    void update(String eventType, String message);
}

class EventManager {
    private static EventManager instance;
    private List<EventListener> listeners = new ArrayList<>();

    private EventManager() {
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void subscribe(EventListener listener) {
        listeners.add(listener);
    }

    public void notify(String eventType, String message) {
        for (EventListener listener : listeners) {
            listener.update(eventType, message);
        }
    }
}

class LogModule implements EventListener {
    @Override
    public void update(String eventType, String message) {
        System.out.println("LogModule: Отримано подію " + eventType + " | Повідомлення: " + message);
    }
}

class UserInterface implements EventListener {
    @Override
    public void update(String eventType, String message) {
        if ("LOGIN_SUCCESS".equals(eventType)) {
            System.out.println("UserInterface: ПРивыт заходь!");
        } else if ("ACCESS_DENIED".equals(eventType)) {
            System.out.println("UserInterface: Увага! Помілка доступа: " + message);
        }
    }
}

class AuthModule {
    public void login(String username) {
        EventManager.getInstance().notify("LOGIN_SUCCESS", "AuthModule. Користувач " + username + " авторизувався");
    }

    public void logout(String username) {
        EventManager.getInstance().notify("LOGOUT", "AuthModule. Користувач " + username + " вийшов");
    }

    public void simulateAccessError() {
        EventManager.getInstance().notify("ACCESS_DENIED", "Невірний пороль");
    }
}

public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();
        LogModule logModule = new LogModule();
        UserInterface userInterface = new UserInterface();

        manager.subscribe(logModule);
        manager.subscribe(userInterface);

        AuthModule authModule = new AuthModule();

        authModule.login("Ivan_Student");
        authModule.simulateAccessError();
        authModule.logout("Ivan_Student");
    }
}
