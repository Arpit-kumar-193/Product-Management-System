package in.ashokIt.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import in.ashokIt.user.User;

public interface UserRepository extends CrudRepository<User, Integer> {
	
	@Query("select u from User u where u.username=:username")
	public User findByUsername(@Param("username") String username);

}
