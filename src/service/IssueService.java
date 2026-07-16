package service;

import java.util.ArrayList;
import model.IssueRecord;
import model.Student;

public class IssueService {
    private ArrayList<IssueRecord> issueRecords;

    public IssueService() {
        issueRecords = new ArrayList<>();
    }

    public void issueBook(IssueRecord issueRecord) {
        issueRecords.add(issueRecord);
        Student student = issueRecord.getStudent();
        student.setBooksIssued(student.getBooksIssued() + 1);
        System.out.println("Book Issued Successfully!");

    }
}
