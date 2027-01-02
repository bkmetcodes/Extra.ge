# Search request

The JSON body of [`/search/ids`](POST-search-ids.md) and [`/search/filters`](POST-search-filters.md). Part of the [Mercury API](../MercuryApi.md).

```jsonc
{
  "searchText": "…",                   // String?
  "priceFrom": 10.0,                   // Double?
  "priceTo": 100.0,                    // Double?
  "categoryId": 1,                     // Int?
  "categorySlug": "…",                 // String?
  "sortBy": 0,                         // Int
  "pageNumber": 1,                     // Int
  "pageSize": 45,                      // Int
  "setIds": [1],                       // [Int]?
  "isRequestFromSalePage": false,      // Boolean?
  "isSellerPageRequest": false,        // Boolean?
  "attributes": { "…": ["…"] },        // Map<String, [String]>
  "appliedAttributeCode": "…",         // String?
  "isOnSale": false,                   // Boolean?
  "isRequestFromCategoryPage": false,  // Boolean?
  "isBaseRequest": false,              // Boolean?
  "sellerIds": [1],                    // [Int]
  "brandIds": [1]                      // [Int]
}
```

A field that is `null` is left out.

| Field | Type | Default | Meaning |
|---|---|---|---|
| `searchText` | `String?` | `null` | The text the user searched for |
| `priceFrom` | `Double?` | `null` | Lowest price |
| `priceTo` | `Double?` | `null` | Highest price |
| `categoryId` | `Int?` | `null` | Only offers in this category |
| `categorySlug` | `String?` | `null` | Slug of the category in `categoryId`. TBD: whether both are needed |
| `sortBy` | `Int` | `0` | [`SortBy`](../../data/SortBy.md) |
| `pageNumber` | `Int` | `1` | The page to return, starting at `1` |
| `pageSize` | `Int` | `45` | The most IDs on one page |
| `setIds` | `[Int]?` | `null` | Only offers in these sets |
| `isRequestFromSalePage` | `Boolean?` | `null` | Whether the search comes from the sale page |
| `isSellerPageRequest` | `Boolean?` | `null` | Whether the search comes from a seller page |
| `attributes` | `Map<String, [String]>` | `{}` | The selected attribute filters: the `code` of each [attribute](POST-search-filters.md#attribute), mapped to its selected values |
| `appliedAttributeCode` | `String?` | `null` | TBD: the `code` of the attribute the user changed last |
| `isOnSale` | `Boolean?` | `null` | Only offers on sale |
| `isRequestFromCategoryPage` | `Boolean?` | `null` | Whether the search comes from a category page |
| `isBaseRequest` | `Boolean?` | `null` | TBD |
| `sellerIds` | `[Int]` | `[]` | Only offers of these sellers. Empty: no filter |
| `brandIds` | `[Int]` | `[]` | Only offers of these brands. Empty: no filter |
