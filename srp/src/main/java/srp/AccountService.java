package srp;

import java.util.List;

public class AccountService {

    private final TransactionRepository transactionRepository;
    private final Clock clock;
    private final PrintStatementService printStatementService;

    public AccountService(TransactionRepository transactionRepository, Clock clock, PrintStatementService printStatementService) {
        this.transactionRepository = transactionRepository;
        this.clock = clock;
        this.printStatementService = printStatementService;
    }

    public void deposit(int amount) {
        transactionRepository.add(transactionWith(amount));
    }


    public void withdraw(int amount) {
        transactionRepository.add(transactionWith(-amount));
    }

    public void printStatement() {
        List<Transaction> transactionsToPrint = transactionRepository.all();
        this.printStatementService.printStatement(transactionsToPrint);
    }

    private Transaction transactionWith(int amount) {
        return new Transaction(clock.today(), amount);
    }
}