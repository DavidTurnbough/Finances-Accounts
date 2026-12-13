package turnbough.accounts.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import turnbough.accounts.models.Account;
import turnbough.accounts.services.AccountService;

import java.util.List;

/**
 * Rest Controller responsible for endpoints related to accounts.
 * All routes exposed by this controller are mapped under the {@code /accounts} base path.
 *
 * @author David Turnbough
 */
@RestController
@RequestMapping("api/accounts")
public class AccountController
{
	/*
	 * Variables
	 */
	private final AccountService accountService;

	/*
	* Constructors
	 */
	/**
	 * Constructs a new {@code AccountService} and initializes its required dependencies.
	 * Injection is handled automatically via constructor-based dependency injection.
	 *
	 * @param accountService the business service layer responsible for executing account operations
	 */
	public AccountController(AccountService accountService)
	{
		this.accountService = accountService;
	}

	/*
	* Get Mapping
	 */
	/**
	 * Retrieves a list of all {@code accounts}.
	 *
	 * @return the list of active accounts in the system
	 */
	@GetMapping("/allAccounts")
	public Page<Account> getAllAccounts(@PageableDefault(page = 0, size = 20, direction = Sort.Direction.DESC) Pageable pageable)
	{
		return accountService.getAllAccounts(pageable);
	}

	/**
	 * Retrieves an {@code account} with the corresponding account id.
	 *
	 * @param accountId the account id of the account to be returned.
	 * @return the account corresponding to the submitted account id
	 */
	@GetMapping("/accountId={accountId}")
	public Account getAccountById(@PathVariable Long accountId)
	{
		return accountService.getAccountById(accountId);
	}

	/**
	 * Retrieves an account by its requested name.
	 *
	 * @param accountName the {@code account} name to retrieve
	 * @return the account with the submitted name
	 */
	@GetMapping("/accountName={accountName}")
	public Page<Account> getAccountByName(@PageableDefault(page = 0, size = 20, direction = Sort.Direction.DESC) Pageable pageable, @PathVariable String accountName)
	{
		return accountService.getAccountByName(pageable, accountName);
	}

	/**
	 * Retrieves a list of {@code accounts} by the account type.
	 *
	 * @param accountType the type of account to search the system
	 * @return the list of accounts with the account type
	 */
	@GetMapping("/accountType={accountType}")
	public List<Account> getAccountsByType(@PathVariable String accountType)
	{
		return accountService.getAccountsByAccountType(accountType);
	}

	/*
	* POST MAPPING
	 */
	/**
	 * Creates a new account in the system.
	 *
	 * @param account the account to be added to the system
	 * @return the {@code account} added to the system
	 */
	@PostMapping("")
	public Account createAccount(@RequestBody Account account)
	{
		return accountService.createAccount(account);
	}

	// Put Mapping
	/**
	 * Updates an existing account in the system.
	 *
	 * @param account the {@code account} that is to be updated
	 * @return a {@link ResponseEntity} containing the updated {@link Account}
	 */
	public ResponseEntity<Account> updateAccount(@RequestBody Account account)
	{
		return accountService.updateAccount(account);
	}

	/*
	* DELETE MAPPING
	 */
	/**
	 * Removes all accounts from the system
	 *
	 * @return a {@link ResponseEntity} containing a status code
	 */
	@DeleteMapping("")
	public ResponseEntity<Void> deleteAllAccounts()
	{
		return accountService.deleteAllAccounts();
	}

	/**
	 * Removes an account with the given {@code accountId} from the system.
	 *
	 * @param accountId the id of the account to be deleted
	 */
	@DeleteMapping("/{accountId}")
	public ResponseEntity<Void> deleteAccountById(@PathVariable Long accountId)
	{
		return accountService.deleteAccountByAccountId(accountId);
	}
}
