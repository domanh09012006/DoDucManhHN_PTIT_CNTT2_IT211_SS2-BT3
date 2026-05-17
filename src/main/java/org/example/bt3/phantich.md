Phần 1 - Phân tích logic 

HTTP Status Codes giúp client biết chính xác kết quả request:

200 OK: thành công
201 Created: tạo mới thành công
204 No Content: xóa thành công
404 Not Found: không tìm thấy dữ liệu

Nếu API trả về null thay vì:

ResponseEntity<>(HttpStatus.NOT_FOUND)

thì client khó xác định:

dữ liệu không tồn tại
hay server bị lỗi
hay response bị rỗng

Điều này làm xử lý lỗi không rõ ràng và thiếu ổn định.