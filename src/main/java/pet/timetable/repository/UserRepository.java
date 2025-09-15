package pet.timetable.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pet.timetable.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
