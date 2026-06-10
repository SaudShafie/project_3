package org.example.project_3.Repository;

import org.example.project_3.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<User, Integer> {

    User findUsersByUsername(String username);

    User findUsersById(Integer id);

    User findUsersByEmail(String email);
}
