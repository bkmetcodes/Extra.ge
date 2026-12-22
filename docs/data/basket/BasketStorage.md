# Basket storage

Part of the [Basket repository](../BasketRepository.md).

One table, `basket_products`, with one row per offer. `offerStatus` is an [`OfferStatus`](../OfferStatus.md). `pricing` is not stored.

`attributes` holds the product's attributes, such as its size, as name and value pairs. They are stored in one column as JSON. A column that can't be read gives an empty list.

```kotlin
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters

@Entity(tableName = "basket_products")
@TypeConverters(BasketProductAttributesConverter::class)
data class BasketProduct(
    @PrimaryKey val offerSecondaryId: Int,
    val productSecondaryId: Int,
    val productSlug: String,
    val productId: String?,
    val offerReferenceId: Int?,
    val productTitle: String?,
    val productMainImage: String?,
    val sellerSecondaryId: Int?,
    val sellerCommercialTitle: String?,
    val offerPrice: Double?,
    val offerDiscountPrice: Double?,
    val offerDiscountPercent: Double?,
    val offerStatus: OfferStatus?,
    val quantity: Int,
    val originalQuantity: Int?,
    val attributes: List<BasketProductAttribute>,
)
```

```kotlin
import androidx.room.TypeConverter
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class BasketProductAttribute(
    val name: String,
    val value: String,
)

class BasketProductAttributesConverter {

    @TypeConverter
    fun toJson(attributes: List<BasketProductAttribute>): String = Json.encodeToString(attributes)

    @TypeConverter
    fun fromJson(json: String): List<BasketProductAttribute> =
        try {
            Json.decodeFromString(json)
        } catch (_: IllegalArgumentException) {
            emptyList()
        }
}
```

```kotlin
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface BasketDao {

    @Query("SELECT * FROM basket_products")
    fun observeProducts(): Flow<List<BasketProduct>>

    @Query("SELECT COUNT(*) FROM basket_products")
    fun observeProductCount(): Flow<Int>

    @Upsert
    suspend fun upsert(products: List<BasketProduct>)

    @Query("DELETE FROM basket_products")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(products: List<BasketProduct>) {
        deleteAll()
        upsert(products)
    }
}
```
