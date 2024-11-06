package vn.walletdemo.notify

/** Nội dung thông báo gửi khách. Không chèn SĐT, email hay số thẻ vào nội dung. */
object Templates {
    fun refund(refundId: String, status: String): Pair<String, String> = when (status) {
        "approved" -> "Hoàn tiền thành công" to "Yêu cầu $refundId đã được duyệt, tiền về ví trong 24 giờ."
        "manual_review" -> "Đang xem xét hoàn tiền" to "Yêu cầu $refundId đang được CSKH xem xét, có kết quả trong 24 giờ."
        "partial" -> "Hoàn tiền một phần" to "Yêu cầu $refundId được hoàn một phần, chi tiết trong lịch sử giao dịch."
        "rejected" -> "Hoàn tiền bị từ chối" to "Yêu cầu $refundId không đủ điều kiện. Liên hệ CSKH để biết thêm."
        else -> "Cập nhật hoàn tiền" to "Yêu cầu $refundId: $status."
    }

    fun dispute(caseId: String, deadlineDays: Long): Pair<String, String> =
        "Đã mở tranh chấp" to "Hồ sơ $caseId đã mở. Vui lòng nộp bằng chứng trong $deadlineDays ngày."
}


// == ghi chú thay đổi ==
// - Sửa câu chữ thông báo hoàn tiền
// - Không dừng cả lượt khi một kênh lỗi
// - Thêm mẫu thông báo tranh chấp
// - Sửa câu chữ thông báo hoàn tiền
// - Thêm mẫu thông báo tranh chấp
// - Không dừng cả lượt khi một kênh lỗi
