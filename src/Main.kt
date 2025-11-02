class BankSystem {
    val banks = mutableListOf<Bank>()
    val persons = mutableListOf<Person>()
    private var accountCounter = 1

    fun createBank(fullName: String, shortName: String): Bank {
        val bank = Bank(fullName, shortName)
        banks.add(bank)
        println("Создан банк: $bank")
        return bank
    }

    fun createPerson(fullName: String, inn: String, passportSeries: String, passportNumber: String): Person {
        val person = Person(fullName, inn, passportSeries, passportNumber)
        persons.add(person)
        println("Создано физлицо: $fullName")
        return person
    }

    fun openCurrentAccount(person: Person, bank: Bank): CurrentAccount {
        val accountNumber = "CUR${accountCounter++}"
        val account = CurrentAccount(accountNumber, bank, person)
        person.currentAccounts.add(account)
        println("Открыт текущий счет для ${person.fullName} в ${bank.shortName}")
        return account
    }

    fun openDepositAccount(
        person: Person,
        bank: Bank,
        initialAmount: Double,
        termMonths: Int,
        minBalance: Double,
        isReplenishable: Boolean,
        isWithdrawable: Boolean,
        interestRate: Double,
        isDailyCapitalization: Boolean,
        isProlongable: Boolean
    ): DepositAccount? {

        if (person.depositAccounts.any { it.bank == bank }) {
            println("Уже есть депозит в этом банке!")
            return null
        }

        val currentAccount = person.currentAccounts.firstOrNull { it.bank == bank }
        if (currentAccount == null || currentAccount.balance < initialAmount) {
            println("Недостаточно средств на текущем счете!")
            return null
        }

        val accountNumber = "DEP${accountCounter++}"
        val deposit = DepositAccount(
            accountNumber, bank, person, termMonths, minBalance,
            isReplenishable, isWithdrawable, interestRate, isDailyCapitalization, isProlongable
        )

        if (deposit.depositFromCurrent(initialAmount, currentAccount)) {
            person.depositAccounts.add(deposit)
            val expectedIncome = deposit.calculateExpectedIncome()
            println("Открыт депозит! Ожидаемый доход: $expectedIncome руб.")
            return deposit
        }

        return null
    }

    fun takeCredit(
        person: Person,
        bank: Bank,
        amount: Double,
        interestRate: Double,
        termMonths: Int
    ): CreditAccount? {

        if (person.creditAccounts.any { it.bank == bank }) {
            println("Уже есть кредит в этом банке!")
            return null
        }

        val accountNumber = "CRD${accountCounter++}"
        val credit = CreditAccount(accountNumber, bank, person, amount, interestRate, termMonths)

        val currentAccount = person.currentAccounts.firstOrNull { it.bank == bank }
        if (currentAccount != null) {
            currentAccount.deposit(amount)
            person.creditAccounts.add(credit)

            val monthlyPayment = credit.calculateMonthlyPayment()
            val totalOverpayment = credit.calculateTotalOverpayment()

            println("Кредит выдан! Ежемесячный платеж: $monthlyPayment руб., переплата: $totalOverpayment руб.")
            return credit
        }

        println("Нет текущего счета в этом банке!")
        return null
    }
}

fun main() {
    val system = BankSystem()

    // Создаем банки
    val sber = system.createBank("Сбербанк России", "Сбербанк")
    val vtb = system.createBank("Банк ВТБ", "ВТБ")

    // Создаем физлиц
    val ivanov = system.createPerson("Иванов Иван Иванович", "123456789012", "4500", "123456")
    val petrov = system.createPerson("Петров Петр Петрович", "987654321098", "4501", "654321")

    // Открываем счета
    val ivanovSberAccount = system.openCurrentAccount(ivanov, sber)
    ivanovSberAccount.deposit(100000.0)

    val ivanovVtbAccount = system.openCurrentAccount(ivanov, vtb)
    ivanovVtbAccount.deposit(50000.0)

    // Открываем депозит
    system.openDepositAccount(ivanov, sber, 50000.0, 12, 10000.0,
        true, false, 20.0, true, true)

    // Берем кредит
    system.takeCredit(petrov, vtb, 100000.0, 15.0, 24)

    // Выводим отчеты
    println("\n=== ОТЧЕТЫ ===")
    println("Текущие счета Иванова:")
    println(ivanov.getCurrentAccountsInfo())

    println("\nДепозитные счета Иванова:")
    println(ivanov.getDepositAccountsInfo())

    println("\nКредитные счета Петрова:")
    println(petrov.getCreditAccountsInfo())
}