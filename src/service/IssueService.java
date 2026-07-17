package service;

import java.util.ArrayList;
import model.IssueRecord;
import model.Student;

public class IssueService {
    private ArrayList<IssueRecord> issueRecords;
    private int nextIssueId = 1;

    public IssueService() {
        issueRecords = new ArrayList<>();
    }

    public void issueBook(IssueRecord issueRecord) {
        issueRecords.add(issueRecord);
        Student student = issueRecord.getStudent();
        student.setBooksIssued(student.getBooksIssued() + 1);
        System.out.println("Book Issued Successfully!");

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
        issue.setReturnDate("18-07-2026");

        Student student = issue.getStudent();
        student.setBooksIssued(student.getBooksIssued() - 1);

        System.out.println("Book Returned Successfully!");

    }

}
