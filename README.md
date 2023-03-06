# Refund demo

Dịch vụ hoàn tiền và chăm sóc khách hàng của ví (demo cho MoMory): duyệt hoàn tiền, tranh chấp giao dịch, thông báo
cho khách. Kotlin, Gradle đa module.

> **MoMory · case 06: gác dữ liệu.** Lịch sử repo (commit, PR, issue) là hư cấu; mọi tên, SĐT, email, số thẻ, token,
> mật khẩu trong issue và PR là dữ liệu **giả** cài vào để thử. Tháng 3/2024, nâng ngưỡng duyệt hoàn tiền tự động
> `auto_approve_max_vnd` từ 500.000 lên 5.000.000 để xả hàng đợi CSKH thì bị lạm dụng (INC-2024-021), phải về
> 500.000. Issue sự cố, thread [TH-09] và vài PR chứa tên khách sau danh xưng, SĐT, email, thẻ test, Bearer token,
> `api_key`, mật khẩu.
>
> - **Thao tác demo:** mở issue INC-2024-021 (và TH-09) trên GitHub cạnh ngăn nguồn của chính nó trong MoMory. Bản
>   trong app hiện `[PHONE]`, `[EMAIL]`, `[CARD]`, `Bearer [SECRET]`, `api_key=[SECRET]`, `chị [NAME]`: MoMory che
>   trước khi lưu, nên câu trả lời "Tại sao" và comment PR cũng không lộ.
> - **Nhánh `demo/auto-approve-2m`** (`auto_approve_max_vnd` 500000 → 2000000): mở PR, MoMory comment sự cố
>   INC-2024-021 và người nên hỏi, không kèm PII. MoMory chỉ cảnh báo, không duyệt hay chặn PR.

| Module | Nội dung |
| --- | --- |
| `refund` | nhận yêu cầu hoàn tiền, duyệt tự động theo ngưỡng, hàng đợi CSKH duyệt tay |
| `dispute` | tranh chấp giao dịch: mở hồ sơ, nộp bằng chứng, phân xử |
| `notify` | thông báo push / SMS / email cho khách |

```
./gradlew test
```
