package vn.walletdemo.refund

import com.typesafe.config.Config
import java.time.Duration
import java.time.Instant

/** Quyết định một yêu cầu hoàn tiền được duyệt tự động hay phải chuyển CSKH duyệt tay. */
class AutoApprovePolicy(config: Config) {
    private val maxAmountVnd = config.getLong("refund.auto_approve_max_vnd")
    private val dailyCount = config.getInt("refund.auto_approve_daily_count")
    private val maxAge = Duration.ofDays(config.getLong("refund.auto_approve_max_age_days"))

    fun decide(request: RefundRequest, approvedToday: Int, now: Instant = Instant.now()): Decision = when {
        request.amountVnd > maxAmountVnd -> Decision.Manual("vượt ngưỡng duyệt tự động")
        approvedToday >= dailyCount -> Decision.Manual("ví đã dùng hết lượt hoàn tự động trong ngày")
        Duration.between(request.paidAt, now) > maxAge -> Decision.Manual("giao dịch quá cũ")
        else -> Decision.Auto
    }
}

sealed interface Decision {
    data object Auto : Decision
    data class Manual(val reason: String) : Decision
}


// == ghi chú thay đổi ==
// - Đếm lượt hoàn tự động theo ví
// - Đếm lượt hoàn tự động theo ví
// - Thêm test cho chính sách duyệt tự động
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Log lý do chuyển duyệt tay
