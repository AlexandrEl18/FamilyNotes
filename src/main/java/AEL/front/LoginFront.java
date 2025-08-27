package AEL.front;

import AEL.modal.User;
import AEL.repository.UserRepository;
import AEL.session.UserSession;
import javax.swing.*;
import java.util.NoSuchElementException;
import static javax.swing.JOptionPane.ERROR_MESSAGE;

public class LoginFront implements FtBase{
    private final UserRepository userRepository;

    public LoginFront(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void start(UserSession userSession)throws Exception{

        String username = JOptionPane.showInputDialog("Username: ");
        String password = JOptionPane.showInputDialog("Password: ");

        User user=null;
        try {
           user = userRepository.findAll()
                   .stream()
                   .filter(u -> u.isSameUser(username, password))
                   .findFirst()
                   .orElseThrow();
       }
       catch (NoSuchElementException e){
           JOptionPane.showMessageDialog(null,"User not found","ERROR",ERROR_MESSAGE);
           start(userSession);
       }
        userSession.setUser(user);
    }

}
