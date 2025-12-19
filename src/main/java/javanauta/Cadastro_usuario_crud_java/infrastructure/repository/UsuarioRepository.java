package javanauta.Cadastro_usuario_crud_java.infrastructure.repository;

import jakarta.transaction.Transactional;
import javanauta.Cadastro_usuario_crud_java.infrastructure.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
