package in.Ezhil.FinancialManager.repository;

import in.Ezhil.FinancialManager.entity.ProfileEntity;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity,Long>
{
     Optional<ProfileEntity> findByEmail(String email);
     Optional<ProfileEntity> findByActivationToken(String activationToken);


}
