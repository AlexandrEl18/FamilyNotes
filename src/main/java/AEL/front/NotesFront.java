package AEL.front;

import AEL.repository.NotesRepository;
import AEL.session.UserSession;
import javax.swing.*;
import java.util.List;

public class NotesFront implements FtBase{
    private final NotesRepository notesRepository;

    public NotesFront(NotesRepository notesRepository) {
        this.notesRepository = notesRepository;
    }

    @Override
    public void start(UserSession userSession)throws Exception{
        List<String> noteContent = notesRepository.getNoteContent(userSession.getUser().getUsername());
        JOptionPane.showMessageDialog(null,noteContent.toString(),"Old Notes: ",JOptionPane.INFORMATION_MESSAGE);


        String note= JOptionPane.showInputDialog("Your note");
        notesRepository.saveNote(note,userSession.getUser().getUsername());
    }
}

