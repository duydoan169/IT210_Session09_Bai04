Phần 1 - Phân tích & Đề xuất đa giải pháp 

Giải pháp 1: 

Dùng (Client-side State) Ở giải pháp này, khi người dùng bấm "Tiếp", 
dữ liệu từ Bước 1 sẽ được gửi lên Server, sau đó Server lại "ném" ngược toàn bộ dữ liệu đó vào các thẻ ở form của
Bước 2. Cứ thế dồn toa cho đến bước cuối cùng.

Cơ chế: Dữ liệu luôn nằm trên trình duyệt của khách hoặc đang "bay" trên đường truyền HTTP. 
Server không cần nhớ bất cứ thứ gì giữa các bước.


Giải pháp 2: 
Dùng @SessionAttributes (Server-side State) Spring MVC cung cấp Annotation này 
để đánh dấu một Model Object cần được lưu trữ vào HttpSession.

Cơ chế: Dữ liệu được giữ lại trên RAM của Server. Khi người dùng chuyển từ Bước 1 sang Bước 2, 
Spring tự động lấy đối tượng từ Session ra để bạn tiếp tục điền dữ liệu vào, không cần gửi đi gửi lại
toàn bộ khối lượng data khổng lồ (50 trường).


Phần 2 - So sánh & Lựa chọn

Bảo mật (F12) :
Hidden Input : Thấp. Khách có thể F12 sửa giá trị hidden để gửi dữ liệu sai lệch về Server.
@SessionAttributes : Cao. Dữ liệu nằm ở Server, khách không thể can thiệp bằng công cụ trình duyệt.
Độ phức tạp code :
Hidden Input : Cao. Phải viết code để "map" lại hàng chục trường dữ liệu ẩn ở mỗi trang HTML.
@SessionAttributes : Thấp. Spring tự quản lý việc lưu/mở đối tượng, code Java rất sạch.
Rủi ro RAM :
Hidden Input : Không có. Server không lưu gì cả.
@SessionAttributes : Có. Nếu không dọn dẹp, hàng ngàn Session rác sẽ làm phình bộ nhớ RAM.
Băng thông :
Hidden Input : Tốn kém (Gửi đi gửi lại 50 trường dữ liệu qua mỗi bước).
@SessionAttributes : Tiết kiệm (Chỉ gửi dữ liệu của bước hiện tại).