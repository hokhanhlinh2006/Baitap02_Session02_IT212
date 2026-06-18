Hãy viết cho tôi lớp Java `VNPayPaymentService` để thực hiện chức năng thanh toán trực tuyến thông qua VNPay.

Yêu cầu:

* Tuyệt đối không hardcode API Key, Secret Key hoặc bất kỳ thông tin nhạy cảm nào trong mã nguồn.
* Sử dụng biến môi trường (Environment Variable) thông qua hàm `System.getenv()` để lấy khóa bí mật VNPay.
* Tên biến môi trường là `VNPAY_HASH_SECRET`.
* Nếu biến môi trường không tồn tại, có giá trị null hoặc chuỗi rỗng thì phải ném ra ngoại lệ `IllegalStateException` với thông báo rõ ràng.
* Viết mã nguồn Java hoàn chỉnh, có chú thích đầy đủ.
* Tuân thủ các nguyên tắc bảo mật và dễ bảo trì.
* Không sử dụng bất kỳ khóa bí mật thực tế nào trong ví dụ.
