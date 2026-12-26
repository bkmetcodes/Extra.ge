# Wishlist storage

Part of the [Wishlist repository](../WishlistRepository.md).

One table, `wishlist_products`, with one row per offer. `offerStatus` is an [`OfferStatus`](../OfferStatus.md).

```kotlin
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wishlist_products")
data class WishlistProduct(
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
)
```

```kotlin
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface WishlistDao {

    @Query("SELECT * FROM wishlist_products")
    fun observeProducts(): Flow<List<WishlistProduct>>

    @Query("SELECT offerSecondaryId FROM wishlist_products")
    fun observeOfferIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(products: List<WishlistProduct>)

    @Query("DELETE FROM wishlist_products WHERE offerSecondaryId = :offerSecondaryId")
    suspend fun delete(offerSecondaryId: Int)

    @Query("DELETE FROM wishlist_products")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(products: List<WishlistProduct>) {
        deleteAll()
        insert(products)
    }
}
```

Notes:

- `replaceAll` runs in one transaction, so a half-updated list is never visible.
- `offerSecondaryId` is the primary key, so an offer the backend returns twice is stored once.
