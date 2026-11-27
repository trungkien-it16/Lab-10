# Null Show và Observer (Exercise 6.13, 8.6, 8.7)

Hai bài tập áp dụng Observer pattern cho class `Program` (lịch chiếu bảy ngày trong tuần, mỗi ngày có đúng một `Show`, ngày không có show dùng "null show"):

| Bài | Chiến lược | Interface observer | Package |
|---|---|---|---|
| 8.6 | **push** | một interface | `Ex8.6` |
| 8.7 | **pull** | hai interface, tách theo Interface Segregation | `Ex8.7` |

Cả hai đều dùng lời giải Exercise 6.13: `Program` lưu null show bằng hằng `NULL_SHOW`, và client kiểm tra bằng `Program.isNull(show)`.

## Cấu trúc

```
src/
├── ex86/
│   ├── Show.java                    interface Show (description, runningTime, copy)
│   ├── SimpleShow.java              Show đơn giản dùng để chạy thử
│   ├── Program.java                 lời giải Exercise 6.13
│   ├── ProgramObserver.java         interface observer duy nhất
│   ├── ObservableProgram.java       subject, bọc Program và thông báo cho observer
│   ├── ConcreteProgramObserver.java observer giả, in sự kiện ra console
│   └── Main.java
└── ex87/
    ├── Show.java
    ├── SimpleShow.java
    ├── Program.java
    ├── ProgramAdditionObserver.java observer cho sự kiện thêm show
    ├── ProgramRemovalObserver.java  observer cho sự kiện xóa show và clear
    ├── ObservableProgram.java       subject, implements Iterable<Show>
    ├── ConcreteObserver1.java       chỉ quan tâm sự kiện thêm
    ├── ConcreteObserver2.java       chỉ quan tâm sự kiện xóa và clear
    ├── ConcreteObserver3.java       quan tâm cả hai loại sự kiện
    └── Main.java
```

## Bài 8.6: push, một interface

- `ProgramObserver` có ba phương thức: `showAdded(Show, Day)`, `showRemoved(Show, Day)` và `programCleared()`.
- `ObservableProgram` giữ danh sách observer. Khi `add`, `remove` hoặc `clear` được gọi, nó cập nhật `Program` bên trong rồi gọi observer tương ứng.
- Show và ngày được truyền thẳng vào tham số, observer không cần hỏi lại subject. Với `remove`, show bị xóa được lấy ra **trước** khi xóa để gửi cho observer.

## Bài 8.7: pull, hai interface

- `ProgramAdditionObserver` có `showAdded(Iterable<Show>)`.
- `ProgramRemovalObserver` có `showRemoved(Iterable<Show>)` và `programCleared()`. Hàm `programCleared()` không có tham số vì sau khi xóa không còn gì để pull.
- **Pull:** thông báo không mang dữ liệu thay đổi. Observer nhận `Iterable<Show>` và tự duyệt để lấy các show hiện có.
- **Interface Segregation:** observer chỉ thấy `Iterable<Show>` (chỉ đọc), không thấy `add`, `remove`, `clear` của `ObservableProgram`.
- `iterator()` duyệt đủ bảy ngày theo thứ tự MONDAY đến SUNDAY và trả về iterator của danh sách bất biến, nên observer không thể gọi `remove()` để phá bất biến "mỗi ngày có đúng một show".
- Null show vẫn xuất hiện khi duyệt. Observer lọc bằng `Program.isNull(show)`.
- `addObserver` bị overload cho hai interface. `ConcreteObserver3` thuộc cả hai nên phải ép kiểu khi đăng ký:

  ```java
  program.addObserver((ProgramAdditionObserver) observer3);
  program.addObserver((ProgramRemovalObserver) observer3);
  ```

## Yêu cầu

- JDK 16 trở lên (cần có `javac`, không chỉ JRE).

## Cách chạy

Mở terminal (hoặc Command Prompt) tại thư mục có `src`.

Bài 8.6:

```
mkdir out
javac -d out src/Ex8.6/*.java
java -cp out Ex8.6.Main
```

Bài 8.7:

```
mkdir out
javac -d out src/Ex8.7/*.java
java -cp out Ex8.7.Main
```

Trên Windows, đổi `/` thành `\` trong đường dẫn `src` nếu terminal báo lỗi. Thêm `-ea` sau `java` nếu muốn bật `assert`, ví dụ `java -ea -cp out Ex8.6.Main`.

### Chạy bằng Eclipse

1. File > New > Java Project, đặt tên tùy ý.
2. Chép thư mục `Ex8.6` và `Ex8.7` trong `src` vào thư mục `src` của project, rồi Refresh (F5).
3. Chuột phải `Main.java` của bài cần chạy > Run As > Java Application.

## Kết quả mong đợi

Bài 8.6:

```
Added on FRIDAY: Hamlet
Added on SATURDAY: Hamlet
Removed from FRIDAY: Hamlet
Program cleared
true
```

Dòng cuối là `true` vì sau `clear()` show ngày thứ Bảy là null show.

Bài 8.7:

```
Show added. Program now:
  Hamlet
[3] added
Show added. Program now:
  Hamlet
  Macbeth
[3] added
Show removed. Program now:
  Macbeth
[3] removed
Program cleared
[3] cleared
```

## Ghi chú

`Show.java` và `SimpleShow.java` chỉ để project chạy độc lập. Khi gộp vào project của bạn, hãy bỏ hai file này và dùng `Show` sẵn có.