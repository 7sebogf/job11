class Bank(val fullName: String, val shortName: String) {
    val currentAccountInterest: Double = (0.1 + Math.random() * 1.9) // 0.1% - 2%

    override fun toString(): String = "$fullName ($shortName)"
}