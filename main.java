import java.util.ArrayList;
import java.util.List;

interface ConferenceMediator {
    void sendMessage(String message, User sender);
    void notifyMicrophoneChange(User sender, boolean isOn);
    void notifyCameraChange(User sender, boolean isOn);
    void notifyScreenShare(User sender, boolean isSharing);
}

class ConcreteConferenceMediator implements ConferenceMediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receiveMessage(message, sender);
            }
        }
    }

    @Override
    public void notifyMicrophoneChange(User sender, boolean isOn) {
        for (User user : users) {
            if (user != sender) {
                user.updateMicrophoneStatus(sender, isOn);
            }
        }
    }

    @Override
    public void notifyCameraChange(User sender, boolean isOn) {
        for (User user : users) {
            if (user != sender) {
                user.updateCameraStatus(sender, isOn);
            }
        }
    }

    @Override
    public void notifyScreenShare(User sender, boolean isSharing) {
        for (User user : users) {
            if (user != sender) {
                user.updateScreenShareStatus(sender, isSharing);
            }
        }
    }
}

abstract class User {
    protected String name;
    protected ConferenceMediator mediator;

    public User(String name, ConferenceMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public abstract void sendMessage(String message);
    public abstract void receiveMessage(String message, User sender);

    public abstract void toggleMicrophone(boolean isOn);
    public abstract void toggleCamera(boolean isOn);
    public abstract void toggleScreenShare(boolean isSharing);

    public abstract void updateMicrophoneStatus(User sender, boolean isOn);
    public abstract void updateCameraStatus(User sender, boolean isOn);
    public abstract void updateScreenShareStatus(User sender, boolean isSharing);
}

class ConcreteUser extends User {

    public ConcreteUser(String name, ConferenceMediator mediator) {
        super(name, mediator);
    }

    @Override
    public void sendMessage(String message) {
        System.out.println(name + " отправляет сообщение: " + message);
        mediator.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message, User sender) {
        System.out.println(name + " получил сообщение от " + sender.name + ": " + message);
    }

    @Override
    public void toggleMicrophone(boolean isOn) {
        System.out.println(name + " микрофон " + (isOn ? "включен" : "выключен"));
        mediator.notifyMicrophoneChange(this, isOn);
    }

    @Override
    public void toggleCamera(boolean isOn) {
        System.out.println(name + " камера " + (isOn ? "включена" : "выключена"));
        mediator.notifyCameraChange(this, isOn);
    }

    @Override
    public void toggleScreenShare(boolean isSharing) {
        System.out.println(name + " демонстрация экрана " + (isSharing ? "началась" : "остановлена"));
        mediator.notifyScreenShare(this, isSharing);
    }

    @Override
    public void updateMicrophoneStatus(User sender, boolean isOn) {
        System.out.println(name + " видит, что у " + sender.name + " микрофон " + (isOn ? "включен" : "выключен"));
    }

    @Override
    public void updateCameraStatus(User sender, boolean isOn) {
        System.out.println(name + " видит, что у " + sender.name + " камера " + (isOn ? "включена" : "выключена"));
    }

    @Override
    public void updateScreenShareStatus(User sender, boolean isSharing) {
        System.out.println(name + " видит, что " + sender.name + " " + (isSharing ? "делится экраном" : "закрыл демонстрацию экрана"));
    }
}

public class Main {
    public static void main(String[] args) {
        ConcreteConferenceMediator mediator = new ConcreteConferenceMediator();

        User alice = new ConcreteUser("Галия", mediator);
        User bob = new ConcreteUser("Айнур", mediator);
        User charlie = new ConcreteUser("Камилла", mediator);

        mediator.addUser(alice);
        mediator.addUser(bob);
        mediator.addUser(charlie);

        alice.sendMessage("Привет всем!");
        bob.toggleMicrophone(true);
        charlie.toggleCamera(true);
        alice.toggleScreenShare(true);
    }
}
