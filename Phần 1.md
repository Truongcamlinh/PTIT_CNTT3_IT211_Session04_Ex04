Code sai:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }

Có ít nhất 2 lỗi:

Lỗi 1: Dùng sai HTTP Method

Đang cập nhật sản phẩm nhưng lại dùng:

@PostMapping

POST thường dùng để tạo mới. Cập nhật toàn bộ tài nguyên nên dùng:

@PutMapping

Lỗi 2: Endpoint chưa chuẩn nếu controller đã có /api/v1/products

Nếu controller đã khai báo:

@RequestMapping("/api/v1/products")

thì method không nên viết:

@PostMapping("/products/{productId}")

vì URL sẽ thành:

/api/v1/products/products/{productId}

Đúng hơn là:

@PutMapping("/{productId}")

Lỗi 3: Trả về Product trực tiếp nên khó xử lý lỗi

Nếu productId không tồn tại, cần trả về lỗi rõ ràng như 404 Not Found.

Vì vậy nên dùng:

ResponseEntity<?>

để tùy trường hợp trả về sản phẩm hoặc thông báo lỗi.