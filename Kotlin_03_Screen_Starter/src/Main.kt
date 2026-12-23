fun main() {
    val cart = Cart()
    val mug = Product("M1", "Кружка", 450)
    val sticker = Product("S1", "Стикер", 90)

    cart.add(mug)
    cart.add(sticker)
    cart.add(mug)

    println("1. В корзине ${cart.count()} шт. на ${cart.total()} руб.")
    println("2. S1 → ${cart.findBySku("S1")}")
    println("2. X9 → ${cart.findBySku("X9")}")
    println("3. Удалили X9 → ${cart.removeOne("X9")}")
    println("3. Удалили M1 → ${cart.removeOne("M1")}")
    println("Осталось ${cart.count()} шт. на ${cart.total()} руб.")
}
