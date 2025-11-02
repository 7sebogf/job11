class Person(val fullName: String, val inn: String, val passportSeries: String, val passportNumber: String) {
    val currentAccounts = mutableListOf<CurrentAccount>()
    val depositAccounts = mutableListOf<DepositAccount>()
    val creditAccounts = mutableListOf<CreditAccount>()

    fun getCurrentAccountsInfo(): String {
        return if (currentAccounts.isEmpty()) "Нет текущих счетов"
        else currentAccounts.joinToString("\n") { it.getInfo() }
    }

    fun getCreditAccountsInfo(): String {
        return if (creditAccounts.isEmpty()) "Нет кредитных счетов"
        else creditAccounts.joinToString("\n") { it.getInfo() }
    }

    fun getDepositAccountsInfo(): String {
        return if (depositAccounts.isEmpty()) "Нет депозитных счетов"
        else depositAccounts.joinToString("\n") { it.getInfo() }
    }
}