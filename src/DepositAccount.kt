import java.time.LocalDate
import java.time.temporal.ChronoUnit

class DepositAccount(
    val accountNumber: String,
    val bank: Bank,
    val owner: Person,
    val termMonths: Int,
    val minBalance: Double,
    val isReplenishable: Boolean,
    val isWithdrawable: Boolean,
    val interestRate: Double,
    val isDailyCapitalization: Boolean,
    val isProlongable: Boolean
) {
    var balance: Double = 0.0
    val openDate: LocalDate = LocalDate.now()
    val closeDate: LocalDate = openDate.plusMonths(termMonths.toLong())

    fun depositFromCurrent(amount: Double, currentAccount: CurrentAccount): Boolean {
        if (currentAccount.withdraw(amount)) {
            balance += amount
            println("Средства переведены на депозит!")
            return true
        }
        return false
    }

    fun calculateExpectedIncome(): Double {
        val monthlyRate = interestRate / 12 / 100
        return balance * monthlyRate * termMonths
    }

    fun getInfo(): String = "Депозит $accountNumber в ${bank.shortName}: $balance руб., доходность: ${calculateExpectedIncome()} руб."
}