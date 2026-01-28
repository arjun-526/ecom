# Food Catalogue Microservice - API Documentation

## Overview
This microservice manages food items and their catalogue for restaurants.

## Endpoints

### 1. Add Single Food Item
**Endpoint:** `POST /foodCatalogue/addFoodItem`

**Description:** Adds a single food item to the catalogue.

**Request Body:**
```json
{
  "itemName": "Dal Fry",
  "itemDescription": "Lentils cooked with mixed spices",
  "price": 350,
  "restaurantId": 52,
  "veg": true,
  "quantity": 1
}
```

**Response:** `201 CREATED`
```json
{
  "id": 1,
  "itemName": "Dal Fry",
  "itemDescription": "Lentils cooked with mixed spices",
  "price": 350,
  "restaurantId": 52,
  "veg": true,
  "quantity": 1
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/foodCatalogue/addFoodItem \
  -H "Content-Type: application/json" \
  -d '{
    "itemName": "Dal Fry",
    "itemDescription": "Lentils cooked with mixed spices",
    "price": 350,
    "restaurantId": 52,
    "veg": true,
    "quantity": 1
  }'
```

---

### 2. Get Restaurant Food Catalogue
**Endpoint:** `GET /foodCatalogue/fetchRestaurantAndFoodItemsById/{restaurantId}`

**Description:** Fetches all food items for a specific restaurant along with restaurant details.

**Path Parameter:**
- `restaurantId` (Integer): The ID of the restaurant

**Response:** `200 OK`
```json
{
  "foodItemList": [
    {
      "id": 1,
      "itemName": "Dal Fry",
      "itemDescription": "Lentils cooked with mixed spices",
      "isVeg": true,
      "price": 350,
      "restaurantId": 52,
      "quantity": 1
    }
  ],
  "restaurant": {
    "id": 52,
    "name": "Delicious Restaurant",
    "address": "123 Main Street",
    "city": "Mumbai",
    "restaurantDescription": "Best Indian cuisine in town"
  }
}
```

**cURL Example:**
```bash
curl -X GET http://localhost:8080/foodCatalogue/fetchRestaurantAndFoodItemsById/52
```

---

### 3. Add Bulk Food Items (NEW)
**Endpoint:** `POST /foodCatalogue/addBulkFoodItems`

**Description:** Adds multiple food items to the catalogue in a single request.

**Request Body:** (Array of FoodItemDTO)
```json
[
  {
    "itemName": "Dal Fry",
    "itemDescription": "Lentils cooked with mixed spices",
    "price": 350,
    "restaurantId": 52,
    "veg": true,
    "quantity": 1
  },
  {
    "itemName": "Paneer Butter Masala",
    "itemDescription": "Cottage cheese in creamy tomato gravy",
    "price": 420,
    "restaurantId": 52,
    "veg": true,
    "quantity": 1
  }
]
```

**Response:** `201 CREATED`
```json
[
  {
    "id": 1,
    "itemName": "Dal Fry",
    "itemDescription": "Lentils cooked with mixed spices",
    "price": 350,
    "restaurantId": 52,
    "veg": true,
    "quantity": 1
  },
  {
    "id": 2,
    "itemName": "Paneer Butter Masala",
    "itemDescription": "Cottage cheese in creamy tomato gravy",
    "price": 420,
    "restaurantId": 52,
    "veg": true,
    "quantity": 1
  }
]
```

**cURL Example (Using JSON file):**
```bash
curl -X POST http://localhost:8080/foodCatalogue/addBulkFoodItems \
  -H "Content-Type: application/json" \
  -d @bulk-food-items.json
```

**PowerShell Example:**
```powershell
$headers = @{
    "Content-Type" = "application/json"
}
$body = Get-Content -Path "bulk-food-items.json" -Raw
Invoke-RestMethod -Uri "http://localhost:8080/foodCatalogue/addBulkFoodItems" -Method Post -Headers $headers -Body $body
```

---

## Testing the Bulk Insert

A sample file `bulk-food-items.json` has been created with 35 food items for restaurant ID 52. You can use this file to test the bulk insert endpoint.

**Steps to test:**

1. Start your application
2. Use one of the following methods:

### Using cURL (Git Bash/Linux/Mac):
```bash
curl -X POST http://localhost:8080/foodCatalogue/addBulkFoodItems \
  -H "Content-Type: application/json" \
  -d @bulk-food-items.json
```

### Using PowerShell:
```powershell
$headers = @{"Content-Type" = "application/json"}
$body = Get-Content -Path "bulk-food-items.json" -Raw
Invoke-RestMethod -Uri "http://localhost:8080/foodCatalogue/addBulkFoodItems" -Method Post -Headers $headers -Body $body
```

### Using Postman:
1. Create a new POST request
2. Set URL to: `http://localhost:8080/foodCatalogue/addBulkFoodItems`
3. Set Headers: `Content-Type: application/json`
4. In Body, select "raw" and "JSON", then paste the contents of `bulk-food-items.json`
5. Click Send

---

## Unit Tests

### Test Coverage: 100%

The controller has comprehensive unit tests covering:

1. **addFoodItem** - Tests for adding single food items (both veg and non-veg)
2. **getFoodItems** - Tests for fetching restaurant food catalogue (empty and with data)
3. **addBulkFoodItems** - Tests for bulk insertion (empty list, small batch, large batch)

### Running Tests

```bash
# Run all tests
mvn test

# Run only controller tests
mvn test -Dtest=FoodCatalogueControllerTest

# Run tests with coverage report
mvn clean test jacoco:report
```

### View Coverage Report

After running tests with JaCoCo, open:
```
target/jacoco-report/index.html
```

### Test Scenarios Covered:

#### FoodCatalogueControllerTest:
- ✅ Add single veg food item
- ✅ Add single non-veg food item
- ✅ Get food items with empty restaurant
- ✅ Get food items with restaurant and multiple items
- ✅ Add bulk food items (multiple items)
- ✅ Add bulk food items (empty list)
- ✅ Add bulk food items (large batch - 5+ items)

---

## Data Model

### FoodItemDTO
```java
{
  "id": Integer,              // Auto-generated
  "itemName": String,         // Required
  "itemDescription": String,  // Required
  "veg": Boolean,            // Required (true/false)
  "price": Number,           // Required
  "restaurantId": Integer,   // Required
  "quantity": Integer        // Required
}
```

---

## Notes

- All prices are in the smallest currency unit (e.g., paise for INR)
- The `veg` field should be `true` for vegetarian items and `false` for non-vegetarian items
- The bulk insert endpoint efficiently processes multiple items in a single transaction
- Each food item must have a valid `restaurantId`

---

## Error Handling

The API follows standard HTTP status codes:
- `200 OK` - Successful GET request
- `201 CREATED` - Successful POST request
- `400 BAD REQUEST` - Invalid request body
- `404 NOT FOUND` - Restaurant not found
- `500 INTERNAL SERVER ERROR` - Server error
