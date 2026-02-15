package Bank.src.main.java.com.yashkhetan.Bank.repository;

import com.yashkhetan.Bank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
