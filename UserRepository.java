package in.dp.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.dp.main.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
