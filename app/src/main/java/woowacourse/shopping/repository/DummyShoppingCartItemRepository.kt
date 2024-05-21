package woowacourse.shopping.repository

import woowacourse.shopping.PagingStrategy
import woowacourse.shopping.data.Product

class DummyShoppingCartItemRepository(private val pagingStrategy: PagingStrategy<Product>) :
    ShoppingCartItemRepository {
    override fun addCartItem(product: Product): Int {
        val addedProduct = product.copy(id = cartItems.size + 1)
        cartItems.add(addedProduct)
        return addedProduct.id
    }

    override fun findById(id: Int): Product =
        cartItems.find { it.id == id } ?: throw NoSuchElementException("there is no product with id: $id")

    override fun loadPagedCartItems(page: Int): List<Product> = pagingStrategy.loadPagedData(page, cartItems)

    override fun removeCartItem(productId: Int): Product {
        val product = cartItems.find { it.id == productId } ?: throw NoSuchElementException()
        cartItems.remove(product)
        return product
    }

    override fun clearAllCartItems() {
        cartItems.clear()
    }

    override fun isFinalPage(page: Int): Boolean = pagingStrategy.isFinalPage(page, cartItems)

    companion object {
        private val cartItems = List(10) { i ->
            Product(
                i,
                "https://s3-alpha-sig.figma.com/img/05ef/e578/d81445480aff1872344a6b1b35323488?Expires=1716768000&Key-Pair-Id=APKAQ4GOSFWCVNEHN3O4&Signature=M4f1eRJD9cBxm2tCvzA2tg0dDm63Zu22-WK8EtTWXDnemL9qYi0DzipwbS-wx8tqy~fHLbxWUGQnA9zFlcQAG9NTxKjhu55XgvQHfdQOlXGik1GMJKIINPKGTq09iIfG-xM0Cs~4il-E8C3M7wFcfky5PqicFvNhedNCtMt7orA-sbe2us5qJEBiRnzUawFyqXliyo-NeqOCke87O-nmNMKsEM70x-9gsaFoMfPWXfJE95tSaWU4WVgqRzK91WYo2TivZ2gw68PSajjTTjrJsh0v89nUZ9ZyrNK~TyqdXXSCKA2uGes5t9Eh6I4k59rjUfDtfFv46yo5cNsxfEjEFg__",
                "$i 번째 상품 이름",
                i * 100,
            )
        }.toMutableList()
    }
}
