package ru.netology

val maxLimitForMastercard = 75_000 // максимальная комиссия по мастеркард
val maximumTransferForDay = 150_000
val maximumTransferForMonth = 600_000

fun main() {
    calculateComission("Mir", 0, 150000)
}

fun calculateComission(
    typeOfBankCard: String = "Mir",
    amountOfTransfersMonth: Int = 0,
    amountTransfer: Int,
) {

    when (typeOfBankCard) {
        "Mastercard", "Visa", "Mir" -> {
            if ((amountTransfer + amountOfTransfersMonth) > maximumTransferForMonth) {
                println("Превышен лимит переводов в месяц ")
                return
            }
            if (amountTransfer > maximumTransferForDay) {
                println("Превышен лимит переводов в день")
                return
            }
            if (typeOfBankCard == "Mastercard") {
                if (amountTransfer < maxLimitForMastercard) {
                    println("Комиссия не взымалась")
                } else {

                    val taxableAmount = Math.max(amountTransfer - 75_000.0, 0.0)
                    val commission = taxableAmount * 0.006 + 20.0
                    val finalAmount = amountTransfer + commission

                    println("Операция успешно выполнена. комиссия составила $commission рублей.")
                }

            }
//    За переводы с карты Visa комиссия составит 0,75%, минимальная сумма комиссии 35 руб.
            if (typeOfBankCard == "Visa") {
                val comission = amountTransfer * 0.0075 // высчитали комисиию
                val finalComission = if (comission >= 35) comission else 35
                println("Операция успешно выполнена. Комиссия составила $finalComission")

            }

            if (typeOfBankCard == "Mir") {
                println("Комиссиия не взымается ")
            }
        }

    }
}



