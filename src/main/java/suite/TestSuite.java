package suite;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import runners.*;

import static org.junit.runners.Suite.*;

@RunWith(Suite.class)
@SuiteClasses({

        KreditOrderRunner.class,
        LoanApplicationRunner.class,
        LoanRepaymentRunner.class,
        InternetBankingRunner.class
})

public class TestSuite {

}
