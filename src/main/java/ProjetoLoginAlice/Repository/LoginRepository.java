package ProjetoLoginAlice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ProjetoLoginAlice.Entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername(String username);
}
