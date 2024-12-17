package vn.walletdemo.refund

import java.time.Duration
import java.time.Instant

/** Hàng đợi yêu cầu hoàn tiền chờ CSKH duyệt tay; yêu cầu cũ nhất ra trước. */
class ManualReviewQueue(private val slaHours: Long = 24) {
    private val items = mutableListOf<Pair<RefundRequest, Instant>>()

    fun push(request: RefundRequest, at: Instant = Instant.now()) {
        items += request to at
    }

    fun next(): RefundRequest? {
        val item = items.minByOrNull { (_, at) -> at } ?: return null
        items.remove(item)
        return item.first
    }

    /** Yêu cầu đã chờ quá SLA, để trưởng ca CSKH điều thêm người. */
    fun overdue(now: Instant = Instant.now()): List<RefundRequest> =
        items.filter { (_, at) -> Duration.between(at, now).toHours() >= slaHours }.map { it.first }

    val size: Int get() = items.size
}


// == ghi chú thay đổi ==
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Sửa thông báo lỗi khi thiếu cấu hình
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Thêm SLA cho hàng đợi duyệt tay
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
