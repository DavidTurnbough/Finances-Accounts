/*
 * PURPOSE: Performs the logic of the application: Runs any algorithms or routes any database queries.
 * AUTHOR: David Turnbough
 */
package turnbough.accounts.services;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import turnbough.accounts.models.Account;
import turnbough.accounts.repositories.AccountRepository;

import java.util.List;

/*
 * CLASS: Account Service
 */
@Service
public class AccountService
{

	/*
	 * VARIABLES
	 */
	private final AccountRepository accountRepository;
	private static final Logger log = LogManager.getLogger(AccountService.class);


	/*
	 * CONSTRUCTORS
	 */
	public AccountService(AccountRepository accountRepository)
	{
		this.accountRepository = accountRepository;
	}

	/*
	 * GET SERVICES
	 */
	// @RETURN A list of all accounts, otherwise throws an error.
	public Page<Account> getAllAccounts(Pageable pageable)
	{
		Page<Account> page = accountRepository.findAll(pageable);

		if(page.isEmpty())
		{
			log.info("No transactions found for the requested page");
		}

		return page;
	}

	// @PARAM A unique id for the account to be returned.
	// @RETURN The account with the given id, otherwise returns null.
	public Account getAccountById(Long accountId)
	{
		// TODO: Send message if the account doesn't exist.
		return accountRepository.findById(accountId)
				.orElse(null);
	}

	// @PARAM A name for the account to be returned.
	// @RETURN An account with the given name, otherwise throws an error.
	public Page<Account> getAccountByName(Pageable pageable, String accountName)
	{
		accountName = this.sanitizeInput(accountName);

		if(accountRepository.findByAccountName(pageable, accountName) == null)
		{
			throw new IllegalStateException("Account with name " + accountName + " not found.");
		}

		return accountRepository.findByAccountName(pageable, accountName);
	}

	// @PARAM The type of accounts to be returned.
	// @RETURN A list of all accounts with the given type, otherwise throws an error.
	public List<Account> getAccountsByAccountType(String accountType)
	{
		String sanitizedAccountType = this.sanitizeInput(accountType);

		// If there are no requested account types, throws an error.
		if(accountRepository.getAccountsByAccountType(sanitizedAccountType) == null)
		{
			throw new IllegalStateException("Account type " + accountType + " not found.");
		}

		// Returns all account types.
		if(sanitizedAccountType.equals("all"))
		{
			return accountRepository.findAll();
		}

		// Returns a list of the requested account types.
		return accountRepository.getAccountsByAccountType(sanitizedAccountType);
	}

	/*
	 * POST SERVICES
	 */
	// Purpose: Creates an account. Throws an error if the account already exists.
	// @Param: An account to be added to the database.
	// @Return: Returns the account information once saved.
	public Account createAccount(Account account)
	{
		// Check to ensure the account doesn't exist. Will throw an error if the account already exists.
		if(accountRepository.existsByAccountName(account.getAccountName()))
		{
			throw new IllegalStateException("An account with this name already exists.");
		}

		return accountRepository.save(account);
	}

	/*
	* Put Services
	 */

	/**
	 * Updates an existing account.
	 *
	 * @param account the account information used to update the account
	 *
	 * @return {@link ResponseEntity} with the updated {@link Account}
	 */
	public ResponseEntity<Account> updateAccount(Account account)
	{
		//TODO: Implement exception handling if it does not exist.


		return accountRepository.updateAccount(account);
	}

	/*
	 * DELETE SERVICES
	 */

	/**
	 * Deletes the account with the given ID from the system.
	 *
	 * @param accountId the ID of the account to delete
	 * @return {@code 200 OK} if deleted, {@code 400 Bad Request} if {@code accountId} is null, or {@code 404
	 * Not Found} if no matching account exists
	 */
	public ResponseEntity<Void> deleteAccountByAccountId(Long accountId)
	{
		if(accountId == null)
		{
			return ResponseEntity.badRequest().build();
		}

		if(!accountRepository.existsById(accountId))
		{
			return ResponseEntity.notFound().build();
		}

		accountRepository.deleteById(accountId);
		return ResponseEntity.ok().build();
	}

	/**
	 * Deletes all accounts from the system.
	 *
	 * @return {@code 204 No Content} after all accounts are deleted
	 */
	public ResponseEntity<Void> deleteAllAccounts()
	{
		accountRepository.deleteAllInBatch();

		return ResponseEntity.noContent().build();
	}

	/*
	 * MISC SERVICES
	 */
	// Purpose: Sanitizes the passed String; removes all non-alphanumeric values from the passed String, and converts
	//      the string to all lowercase, and capitalizes the first character.
	// @Param: A string to be sanitized.
	// @Return: A String that has been sanitized.
	private String sanitizeInput(String input)
	{
		String sanatizedInput = "";

		sanatizedInput = input.replaceAll("[^a-zA-Z0-9 ]", "");

		sanatizedInput = sanatizedInput.substring(0, 1).toUpperCase()
				+ sanatizedInput.substring(1).toLowerCase();

		return sanatizedInput;
	}
}
