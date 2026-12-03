package com.studioflow.api.repository;
import com.studioflow.api.entity.Client; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface ClientRepository extends JpaRepository<Client,Long> {
 boolean existsByEmailIgnoreCase(String email);
 boolean existsByEmailIgnoreCaseAndIdNot(String email,Long id);
 @Query("select c from Client c where lower(c.fullName) like lower(concat('%',:name,'%')) order by c.fullName") List<Client> searchByName(@Param("name") String name);
}
