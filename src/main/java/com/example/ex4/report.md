Phần 1: Phân tích & Đề xuất:

1. Input / Output
Input:
- username, password, confirmPassword
- Có thể null hoặc không khớp
Output:
- Hợp lệ → cho đăng ký
- Không hợp lệ → báo lỗi “Mật khẩu không khớp”

2. Hai giải pháp
- Giải pháp 1 – Xử lý thủ công (Controller/Service)
   if (!password.equals(confirmPassword)) {
   bindingResult.rejectValue("confirmPassword", "error", "Mật khẩu không khớp");
   }

- Giải pháp 2 – Custom Validation (Class-level)
   Tạo annotation: @PasswordMatch
   Gắn lên class DTO để kiểm tra 2 field cùng lúc


Phần 2 – So sánh & Lựa chọn
Tiêu chí	            Giải pháp 1 (if-else)	    Giải pháp 2 (Custom Annotation)
Boilerplate code	            Nhiều	                            Ít
Tái sử dụng	                    Kém	                                Tốt
Separation of Concerns	        Vi phạm	                         Đúng chuẩn
Clean Code	                    Không tốt	                        Tốt

=> Lựa chọn: Giải pháp 2 – Custom Validation
Vì: sạch code, tái sử dụng cao, đúng chuẩn Spring/JSR 380
