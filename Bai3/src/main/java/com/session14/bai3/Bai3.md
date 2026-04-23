*Input / Output
️-Input
+productId
+userId
+quantity (thường = 1 trong flash sale)
-Output
+Thành công:Tạo Order, giảm stock
+Thất bại:“Hết hàng” hoặc “Hệ thống bận, thử lại”

*Vấn đề concurrency (cốt lõi)
-Giả sử: Stock = 1
+2 thread cùng chạy:
| Thread A      | Thread B      |
| ------------- | ------------- |
| đọc stock = 1 | đọc stock = 1 |
| trừ -> 0      | trừ -> 0      |

thì kết quả là
2 đơn hàng thành công nhưng thực tế chỉ có 1 sản phẩm nên bị Over-selling

*Giải pháp
-Ý tưởng:
+Thêm @Version vào entity
+Khi update để Hibernate kiểm tra version
+Nếu có người sửa trước thì throw lỗi
+Entity:
@Version
private int version;

+Ưu điểm:Nhanh, không khóa DB
Nhược điểm: Có thể phải retry

Flow xử lý:
START
↓
Begin Transaction
↓
Load Product (lock/version)
↓
Check stock > 0 ?
├── NO → rollback → “Hết hàng”
└── YES
↓
Trừ stock
↓
Tạo Order
↓
Commit
↓
END