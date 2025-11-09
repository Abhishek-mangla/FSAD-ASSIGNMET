package com.fsad.assignment.service;
import com.fsad.assignment.model.Loan;
import com.fsad.assignment.model.Notification;
import com.fsad.assignment.repository.LoanRepository;
import com.fsad.assignment.repository.NotificationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class OverdueCheckService {
  private final LoanRepository loanRepository;
  private final NotificationRepository notificationRepository;
  public OverdueCheckService(LoanRepository loanRepository, NotificationRepository notificationRepository) {
    this.loanRepository = loanRepository;
    this.notificationRepository = notificationRepository;
  }
  @Scheduled(cron="0 0 */6 * * *") // every 6 hours
  public void checkOverdues() {
    LocalDate today = LocalDate.now();
    List<Loan> overdueLoans = loanRepository.findByReturnedFalseAndDueDateBefore(today);
    for (Loan loan : overdueLoans) {
      if (!loan.isOverdue()) {
        loan.setOverdue(true);
        loanRepository.save(loan);
        Notification n = new Notification();
        n.setLoanId(loan.getId());
        n.setMessage("Equipment '" + loan.getEquipment().getName() + "' is overdue since " + loan.getDueDate());
        n.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(n);
      }
    }
  }
}