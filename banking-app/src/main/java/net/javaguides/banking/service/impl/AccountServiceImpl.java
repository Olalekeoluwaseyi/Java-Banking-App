package net.javaguides.banking.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import net.javaguides.banking.dto.AccountDto;
import net.javaguides.banking.entity.Account;
import net.javaguides.banking.mapper.AccountMapper;
import net.javaguides.banking.repository.AccountRepository;
import net.javaguides.banking.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService{
	
	// Inject independence
	private AccountRepository accountRepository;
	
	public AccountServiceImpl (AccountRepository accountRepository) {
		
		this.accountRepository = accountRepository;
	}
	
	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		Account account = AccountMapper.mapToAccount(accountDto);
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}
	
	@Override
	public AccountDto getAccountById (Long id) {
		
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account does not exist"));
		
		return AccountMapper.mapToAccountDto(account);
	}
	
	@Override
	public AccountDto deposit (Long id, double amount) {
		
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account this id does not exist"));
		
		account.setBalance(account.getBalance() + amount);
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}
	
	@Override
	public AccountDto withdraw (Long id, double amount) {
		
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account with this id does not exist"));
		
		if(account.getBalance() < amount) {
			
			throw new RuntimeException("Insufficient Balance");
		}
		account.setBalance(account.getBalance() - amount);
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
		
	}
	
	@Override
	public List<AccountDto> getAllAccounts() {
		
		List<Account> accounts = accountRepository.findAll();
		
		return accounts.stream().map((account) -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
		
	}
	
	@Override
	public void deleteAccount(Long id) {
		
		accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account with the id not found"));
		accountRepository.deleteById(id);
		
	}

}
