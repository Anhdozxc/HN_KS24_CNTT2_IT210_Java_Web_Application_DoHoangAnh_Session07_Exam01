Bài 1 - Module Cập nhật Thông tin Nhà hàng

1) Phân tích logic lỗi Data Binding

Tại sao tên cửa hàng bị null?
Trong Spring MVC, @ModelAttribute map dữ liệu theo tên field trong POJO.

POJO: RestaurantProfile có thuộc tính name.
Form cũ của Fresher dùng name="restaurantName".
Vì key không trùng (restaurantName != name), binder không tìm thấy setter tương ứng cho field name.
Kết quả: profile.getName() nhận null.

Tại sao checkbox active kiểu boolean bị sai?
Với boolean, binder mặc định chỉ hiểu các giá trị quen thuộc như true/false, on/off, yes/no, 1/0.

Form cũ của Fresher có 2 vấn đề:

Checkbox gửi value="MO_CUA" (chuỗi tuỳ biến) -> không convert được sang boolean chuẩn.
Khi bỏ check, trình duyệt không gửi parameter active -> backend không có dữ liệu để cập nhật false nếu không dùng marker.