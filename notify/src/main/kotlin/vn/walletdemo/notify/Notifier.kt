package vn.walletdemo.notify

import org.slf4j.LoggerFactory

/** Một kênh gửi thông báo cho khách: push, SMS hoặc email (qua cổng thông báo nội bộ). */
interface Channel {
    val name: String
    fun send(walletId: String, title: String, body: String)
}

class Notifier(private val channels: List<Channel>) {
    private val log = LoggerFactory.getLogger(Notifier::class.java)

    fun refundStatus(walletId: String, refundId: String, status: String) {
        val (title, body) = Templates.refund(refundId, status)
        broadcast(walletId, refundId, title, body)
    }

    fun disputeOpened(walletId: String, caseId: String, deadlineDays: Long) {
        val (title, body) = Templates.dispute(caseId, deadlineDays)
        broadcast(walletId, caseId, title, body)
    }

    private fun broadcast(walletId: String, ref: String, title: String, body: String) {
        for (ch in channels) {
            runCatching { ch.send(walletId, title, body) }
                .onFailure { log.warn("gửi thông báo {} qua {} lỗi: {}", ref, ch.name, it.message) }
        }
    }
}


// == ghi chú thay đổi ==
// - Thêm kênh email
// - Thêm mẫu thông báo tranh chấp
// - Không dừng cả lượt khi một kênh lỗi
// - Sửa câu chữ thông báo hoàn tiền
// - Sửa câu chữ thông báo hoàn tiền
// - Thêm kênh email
// - Log tên kênh khi gửi lỗi
