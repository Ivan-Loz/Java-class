class Cart {
    private val items = mutableListOf<Product>()

    fun add(product: Product) {
        items.add(product)
    }

    fun count(): Int {
        return items.size
    }

    fun total(): Int {
        var summa =0
        for (item in items){
            summa += item.price
        }
        return summa
    }

    fun findBySku(code: String): Product? {
        return items.find { it.sku == code }
    }

    fun removeOne(code: String): Boolean {
        val rem = items.find { it.sku == code }
        if (rem == null){
            return false
        }
        items.remove(rem)
        return true
    }
}
