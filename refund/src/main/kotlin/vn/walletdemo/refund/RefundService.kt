package vn.walletdemo.refund

import com.typesafe.config.ConfigFactory
import org.slf4j.LoggerFactory
import vn.walletdemo.notify.Notifier
import java.time.Instant

data class RefundRequest(
    val id: String,
    val walletId: String,
    val transactionId: String,
    val amountVnd: Long,
    val paidAt: Instant,
    val reason: String,
    val customerPhone: String,
)

interface RefundStore {
    fun approvedToday(walletId: String): Int
    fun save(request: RefundRequest, status: String)
}

/** Nhận yêu cầu hoàn tiền: duyệt tự động nếu chính sách cho phép, còn lại đưa vào hàng đợi CSKH. */
class RefundService(
    private val store: RefundStore,
    private val notifier: Notifier,
    private val queue: ManualReviewQueue,
    private val policy: AutoApprovePolicy = AutoApprovePolicy(ConfigFactory.load()),
) {
    private val log = LoggerFactory.getLogger(RefundService::class.java)

    fun submit(request: RefundRequest): String {
        log.info("nhận yêu cầu hoàn tiền {} của ví {}", request.id, request.walletId) // không log SĐT khách
        val status = when (val d = policy.decide(request, store.approvedToday(request.walletId))) {
            Decision.Auto -> "approved"
            is Decision.Manual -> {
                log.info("yêu cầu {} chuyển duyệt tay: {}", request.id, d.reason)
                queue.push(request)
                "manual_review"
            }
        }
        store.save(request, status)
        notifier.refundStatus(request.walletId, request.id, status)
        return status
    }
}


// == ghi chú thay đổi ==
// - Log lý do chuyển duyệt tay
// - Log lý do chuyển duyệt tay
// - Thêm test cho chính sách duyệt tự động
// - Refactor RefundService nhận ManualReviewQueue
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Thêm test cho chính sách duyệt tự động
// - Log lý do chuyển duyệt tay
// - Sửa thông báo lỗi khi thiếu cấu hình
// - Thêm SLA cho hàng đợi duyệt tay
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
// - Thêm SLA cho hàng đợi duyệt tay
// - Refactor RefundService nhận ManualReviewQueue
