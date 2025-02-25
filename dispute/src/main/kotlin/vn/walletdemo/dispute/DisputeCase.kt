package vn.walletdemo.dispute

import java.time.Instant

enum class DisputeStatus { OPEN, WAITING_EVIDENCE, IN_REVIEW, RESOLVED_CUSTOMER, RESOLVED_MERCHANT, EXPIRED }

/** Hồ sơ tranh chấp một giao dịch giữa khách và merchant. */
data class DisputeCase(
    val id: String,
    val walletId: String,
    val transactionId: String,
    val amountVnd: Long,
    val openedAt: Instant,
    val status: DisputeStatus = DisputeStatus.OPEN,
    val evidence: List<String> = emptyList(),
) {
    val closed: Boolean
        get() = status in setOf(DisputeStatus.RESOLVED_CUSTOMER, DisputeStatus.RESOLVED_MERCHANT, DisputeStatus.EXPIRED)
}


// == ghi chú thay đổi ==
// - Thêm trạng thái hồ sơ quá hạn
// - Kiểm tra hạn nộp bằng chứng
// - Kiểm tra hạn nộp bằng chứng
