class DayOne {
    val list = arrayOf(
        57,
        57,
        55,
        57,
        76,
        78,
        57,
        45,
        43,
        78,
        43,
        76,
        43,
        78,
        57,
        45,
        57,
        76,
        43,
        43,
        76
    )

    fun getTheMostCommonValues(amount: Int): ArrayList<Int> {
        val countList = ArrayList<Int>()
        val frequencyCounter = mutableMapOf<String, Int>()

        for (item in list) {
            if (frequencyCounter[item.toString()] != null) {
                frequencyCounter[item.toString()] = frequencyCounter[item.toString()]!! + 1
            } else {
                frequencyCounter[item.toString()] = 1
            }
        }

        repeat (amount) {
            val currentBiggestNumber = frequencyCounter.maxBy { it.value }.key
            countList.add(currentBiggestNumber.toInt());
            frequencyCounter.remove(currentBiggestNumber)
        }

        return countList
    }

    fun multipleValues(list: ArrayList<Int>): Int {
        var result = 1

        for (i in list) {
            result = result * i
        }

        return result
    }
}
