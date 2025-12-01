package Repository;

import model.Utilisateur;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {

    @Query("SELECT u FROM Utilisateur u WHERE u.username = :username AND u.password = :password")
    Utilisateur findByUserNameAndPassWord(@Param("username") String username,
                                          @Param("password") String password);
}
