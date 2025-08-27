package AEL.repository;


import AEL.modal.User;

import java.util.List;

public interface UserRepository {
    List<User>findAll() throws Exception;

}
