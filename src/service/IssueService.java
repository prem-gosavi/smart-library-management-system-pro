package service;

import java.util.ArrayList;
import model.IssueRecord;
import model.Student;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;;

public class IssueService {
    private ArrayList<IssueRecord> issueRecords;
    private int nextIssueId = 1;

    public IssueService() {
        issueRecords = new ArrayList<>();
    }

    public void issueBook(IssueRecord issueRecord) {

        // Automatic Dates
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(7));

        issueRecords.add(issueRecord);

        Student student = issueRecord.getStudent();

        student.setBooksIssued(student.getBooksIssued() + 1);

        System.out.println("Book Issued Successfully!");
        System.out.println("Issue Date : " + issueRecord.getIssueDate());
        System.out.println("Due Date   : " + issueRecord.getDueDate());

    }

    public void displayAllIssuedBooks() {

        if (issueRecords.isEmpty()) {
            System.out.println("No Books Issued.");
            return;
        }

        for (IssueRecord issue : issueRecords) {
            System.out.println(issue);
        }

    }

    public IssueRecord searchIssueByBookId(int bookId) {

        for (IssueRecord issue : issueRecords) {

            if (issue.getBook().getBookId() == bookId) {
                return issue;
            }

        }

        return null;

    }

    public int getNextIssueId() {
        return nextIssueId++;
    }

    public void returnBook(int bookId) {

        IssueRecord issue = searchIssueByBookId(bookId);

        if (issue == null) {
            System.out.println("Issue Record Not Found!");
            return;
        }

        if (issue.isReturned()) {
            System.out.println("Book Already Returned!");
            return;
        }

        issue.setReturned(true);

        // Automatic Return Date
        issue.setReturnDate(LocalDate.now());

        Student student = issue.getStudent();
        student.setBooksIssued(student.getBooksIssued() - 1);

        // Fine Calculation
        long latesDays = ChronoUnit.DAYS.between(issue.getDueDate(), issue.getReturnDate());

        if (latesDays > 0) {
            issue.setFine(latesDays * 10);
        } else {
            issue.setFine(0);
        }

        System.out.println("\n========== RETURN DETAILS ==========");
        System.out.println("Book Returned Successfully!");
        System.out.println("Issue Date  : " + issue.getIssueDate());
        System.out.println("Due Date    : " + issue.getDueDate());
        System.out.println("Return Date : " + issue.getReturnDate());
        System.out.println("Late Days   : " + (latesDays > 0 ? latesDays : 0));
        System.out.println("Fine        : ₹" + issue.getFine());

    }

}
