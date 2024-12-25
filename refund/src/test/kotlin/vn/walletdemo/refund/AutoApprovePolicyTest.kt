package vn.walletdemo.refund

import com.typesafe.config.ConfigFactory
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class AutoApprovePolicyTest {
    private val policy = AutoApprovePolicy(ConfigFactory.parseResources("application.conf"))
    private val now = Instant.parse("2024-04-01T03:00:00Z")

    private fun request(amountVnd: Long, paidAt: Instant = now.minusSeconds(3600)) =
        RefundRequest("r1", "w1", "t1", amountVnd, paidAt, "giao dịch lỗi", "0000000000")

    @Test
    fun `số tiền nhỏ thì duyệt tự động`() {
        assertEquals(Decision.Auto, policy.decide(request(200_000), approvedToday = 0, now = now))
    }

    @Test
    fun `vượt ngưỡng thì chuyển duyệt tay`() {
        assertIs<Decision.Manual>(policy.decide(request(600_000), approvedToday = 0, now = now))
    }

    @Test
    fun `hết lượt trong ngày thì chuyển duyệt tay`() {
        assertIs<Decision.Manual>(policy.decide(request(100_000), approvedToday = 3, now = now))
    }

    @Test
    fun `giao dịch quá cũ thì chuyển duyệt tay`() {
        val old = now.minusSeconds(40L * 24 * 3600)
        assertIs<Decision.Manual>(policy.decide(request(100_000, old), approvedToday = 0, now = now))
    }
}


// == ghi chú thay đổi ==
// - Thêm test cho chính sách duyệt tự động
// - Chặn hoàn tự động cho giao dịch quá 30 ngày
