package vn.walletdemo.dispute

import vn.walletdemo.notify.Notifier
import java.time.Duration
import java.time.Instant

/** Tranh chấp giao dịch: khách mở hồ sơ, nộp bằng chứng trong hạn, CSKH phân xử. */
class DisputeService(private val notifier: Notifier, private val evidenceDeadlineDays: Long = 7) {

    fun open(case: DisputeCase): DisputeCase {
        notifier.disputeOpened(case.walletId, case.id, evidenceDeadlineDays)
        return case.copy(status = DisputeStatus.WAITING_EVIDENCE)
    }

    fun addEvidence(case: DisputeCase, fileId: String, now: Instant = Instant.now()): DisputeCase {
        require(case.status == DisputeStatus.WAITING_EVIDENCE) { "hồ sơ ${case.id} không nhận thêm bằng chứng" }
        require(!overDeadline(case, now)) { "hồ sơ ${case.id} đã quá hạn nộp bằng chứng" }
        return case.copy(evidence = case.evidence + fileId)
    }

    fun expire(case: DisputeCase, now: Instant = Instant.now()): DisputeCase =
        if (case.status == DisputeStatus.WAITING_EVIDENCE && overDeadline(case, now)) case.copy(status = DisputeStatus.EXPIRED) else case

    fun startReview(case: DisputeCase): DisputeCase = case.copy(status = DisputeStatus.IN_REVIEW)

    fun resolve(case: DisputeCase, customerWins: Boolean): DisputeCase =
        case.copy(status = if (customerWins) DisputeStatus.RESOLVED_CUSTOMER else DisputeStatus.RESOLVED_MERCHANT)

    private fun overDeadline(case: DisputeCase, now: Instant): Boolean =
        Duration.between(case.openedAt, now).toDays() >= evidenceDeadlineDays
}


// == ghi chú thay đổi ==
// - Đổi hạn nộp bằng chứng sang kiểu Long
// - Kiểm tra hạn nộp bằng chứng
// - Thêm thuộc tính closed cho hồ sơ
// - Kiểm tra hạn nộp bằng chứng
// - Chặn nộp bằng chứng khi đang phân xử
// - Thêm thuộc tính closed cho hồ sơ
// - Thêm thuộc tính closed cho hồ sơ
// - Chặn nộp bằng chứng khi đang phân xử
// - Thêm trạng thái hồ sơ quá hạn
// - Đổi hạn nộp bằng chứng sang kiểu Long
