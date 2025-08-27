package AEL;

import AEL.front.Front;
import AEL.front.LoginFront;
import AEL.front.NotesFront;
import AEL.repository.FileNotesRepository;
import AEL.repository.FileUserRepository;
import AEL.session.UserSession;
import java.nio.file.Path;

public class Main  {
    public static void main(String[] args)throws Exception {
        new Front(
                new LoginFront(
                        new FileUserRepository(
                                Path.of("users.csv")
                        )
                ),
                new NotesFront(
                        new FileNotesRepository(
                                Path.of("notes.csv")
                        )
                )
        ).start(UserSession.INSTANCE);
    }
}