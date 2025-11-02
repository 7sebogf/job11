import java.time.LocalDate

class CreditAccount(
    val accountNumber: String,
    val bank: Bank,
    val owner: Person,
    val creditAmount: Double,
    val interestRate: Double,
    val termMonths: Int,
    val startDate: LocalDate = LocalDate.now()
) {
    var remainingDebt: Double = creditAmount
    var paidInterest: Double = 0.0

    fun calculateMonthlyPayment(): Double {
        val monthlyRate = interestRate / 12 / 100
        return (creditAmount * monthlyRate * Math.pow(1 + monthlyRate, termMonths.toDouble())) /
                (Math.pow(1 + monthlyRate, termMonths.toDouble()) - 1)
    }

    fun calculateTotalOverpayment(): Double {
        return calculateMonthlyPayment() * termMonths - creditAmount
    }

    fun makePayment(amount: Double, currentAccount: CurrentAccount): Boolean {
        if (currentAccount.withdraw(amount)) {
            val interestPart = remainingDebt * (interestRate / 12 / 100)
            val principalPart = amount - interestPart

            paidInterest += interestPart
            remainingDebt -= principalPart

            println("Платеж по кредиту: $amount руб. (проценты: $interestPart руб., основной долг: $principalPart руб.)")
            return true
        }
        return false
    }

    fun getInfo(): String = "Кредит $accountNumber в ${bank.shortName}: остаток долга $remainingDebt руб."
}