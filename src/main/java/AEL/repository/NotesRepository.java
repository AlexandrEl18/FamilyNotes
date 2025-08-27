package AEL.repository;


import java.util.List;

public interface NotesRepository {
    void saveNote(String note,String username)throws Exception;
    List<String> getNoteContent(String username)throws Exception;
}
