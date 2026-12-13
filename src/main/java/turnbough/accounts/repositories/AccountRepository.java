/*
 * PURPOSE:
 * AUTHOR: David Turnbough
 */
package turnbough.accounts.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import turnbough.accounts.models.Account;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long>
{
	boolean existsByAccountName(String accountName);
	Page<Account> findByAccountName(Pageable pageable, String accountName);
	List<Account> getAccountsByAccountType(String accountType);
	ResponseEntity<Account> updateAccount(Account account);
}
