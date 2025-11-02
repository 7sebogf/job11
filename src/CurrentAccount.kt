class CurrentAccount(val accountNumber: String, val bank: Bank, val owner: Person) {
    var balance: Double = 0.0

    fun deposit(amount: Double) {
        balance += amount
        println("Внесено $amount руб. Баланс: $balance руб.")
    }

    fun withdraw(amount: Double): Boolean {
        if (amount <= balance) {
            balance -= amount
            println("Снято $amount руб. Баланс: $balance руб.")
            return true
        }
        println("Недостаточно средств!")
        return false
    }

    fun transferToAnotherAccount(amount: Double, targetAccount: CurrentAccount): Boolean {
        if (withdraw(amount)) {
            targetAccount.deposit(amount)
            println("Перевод выполнен успешно!")
            return true
        }
        return false
    }

    fun getInfo(): String = "Текущий счет $accountNumber в ${bank.shortName}: $balance руб."
}