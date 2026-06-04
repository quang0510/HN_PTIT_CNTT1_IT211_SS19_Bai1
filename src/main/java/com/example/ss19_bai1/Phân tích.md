Phân tích logic

Trong lớp TokenService, thời gian sống của Access Token được khai báo như sau:
private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);

Giá trị này có nghĩa là: 30 giây = 30.000 milliseconds

Khi phương thức generateAccessToken() được gọi:
Date now = new Date();
Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

Hệ thống lấy thời gian hiện tại (now) rồi cộng thêm 30.000 ms
để tạo thời điểm hết hạn

Sau 30 giây, khi người dùng gửi request đến API:
Jwts.parser()
.setSigningKey(SECRET_KEY)
.parseClaimsJws(token);

JWT sẽ phát hiện token đã hết hạn và ném ra ngoại lệ (ExpiredJwtException). Khi đó:
catch (Exception e) {
return false;
}
Phương thức validateToken() trả về false, hệ thống từ chối truy cập
và yêu cầu người dùng đăng nhập lại.

Nguyên nhân gốc rễ

Yêu cầu: Access Token phải có thời hạn 15 phút

Nhưng code hiện tại: TimeUnit.SECONDS.toMillis(30)

chỉ tạo token có thời hạn: 30 giây

Thay vì: 15 phút = 900 giây

Do đó người dùng phải đăng nhập lại chỉ sau 30 giây sử dụng ứng dụng.