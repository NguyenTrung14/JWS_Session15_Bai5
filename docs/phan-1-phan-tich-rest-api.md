# Phan 1 - Phan tich logic RESTful API

## 1. Vai tro cua `@RestController`

`@RestController` danh dau mot class la controller chuyen dung cho REST API. Annotation nay ket hop hai vai tro:

- `@Controller`: cho phep Spring Boot nhan dien class la noi xu ly HTTP request.
- `@ResponseBody`: yeu cau Spring ghi truc tiep gia tri tra ve vao HTTP response body.

Voi API JSON nhu `/api/auth/register` va `/api/auth/login`, `@RestController` giup controller khong render trang HTML. Khi method tra ve mot object Java, Spring se dung message converter, thuong la Jackson, de tu dong chuyen object do thanh JSON.

Vi du response co the duoc serialize thanh JSON:

```json
{
  "success": true,
  "message": "Login successful",
  "username": "quickpay_user"
}
```

Dieu nay phu hop voi mobile app hoac single-page app vi client chi can gui va nhan JSON qua HTTP.

## 2. Vai tro cua `@RequestBody`

`@RequestBody` dung de doc du lieu tu HTTP request body va bind vao mot object Java, thuong la DTO.

Khi client gui request:

```json
{
  "username": "quickpay_user",
  "password": "123456"
}
```

Spring se chuyen JSON tren thanh object `AuthRequest`. Controller khong can doc chuoi JSON thu cong, khong can parse field bang tay, va code ro rang hon:

```java
public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request)
```

Trong bai toan QuickPay, `@RequestBody` giup endpoint dang ky va dang nhap nhan dung du lieu JSON tu mobile client, gom `username` va `password`.

## 3. Vai tro cua `ResponseEntity`

`ResponseEntity` dai dien cho toan bo HTTP response, bao gom:

- HTTP status code.
- Response headers neu can.
- Response body, thuong la DTO duoc chuyen thanh JSON.

Neu controller chi tra ve object, Spring mac dinh thuong tra ve HTTP 200. Tuy nhien voi nghiep vu authentication, ta can status code chinh xac:

- Dang ky thanh cong: HTTP 201 Created.
- Username da ton tai: HTTP 409 Conflict.
- Dang nhap thanh cong: HTTP 200 OK.
- Sai thong tin dang nhap: HTTP 401 Unauthorized.

`ResponseEntity` cho phep controller chu dong tra ve cac status code nay:

```java
return ResponseEntity.status(HttpStatus.CREATED).body(response);
```

Nho do REST API vua tra ve JSON ro rang, vua truyen dung y nghia thanh cong/that bai qua HTTP status code de client xu ly.

## 4. Lien he voi PasswordEncoder

Voi API dang ky, password khong duoc luu dang plain text. Service can dung `PasswordEncoder`, vi du `BCryptPasswordEncoder`, de ma hoa password truoc khi luu:

```java
String encodedPassword = passwordEncoder.encode(rawPassword);
```

Voi API dang nhap, he thong khong ma hoa lai roi so sanh chuoi truc tiep. Thay vao do, Spring Security dung `PasswordEncoder.matches(rawPassword, encodedPassword)` ben trong qua trinh authentication de kiem tra password nguoi dung nhap co khop voi password da ma hoa hay khong.

Ket hop `@RestController`, `@RequestBody`, `ResponseEntity` va `PasswordEncoder` giup xay dung API authentication dung chuan RESTful, an toan hon va san sang tich hop voi ung dung mobile QuickPay.
