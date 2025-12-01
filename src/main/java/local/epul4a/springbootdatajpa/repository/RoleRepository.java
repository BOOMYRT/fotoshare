package local.epul4a.springbootdatajpa.repository;

import local.epul4a.springbootdatajpa.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}