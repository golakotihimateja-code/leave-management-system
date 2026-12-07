# Test Cases

## TC-001 Apply Leave Request

Steps:
1. Open application
2. Enter employee details
3. Submit leave request

Expected Result:
Leave request is saved with PENDING status.

---

## TC-002 Approve Leave Request

Steps:
1. Create leave request
2. Click Approve

Expected Result:
Status changes to APPROVED.

---

## TC-003 Reject Leave Request

Steps:
1. Create leave request
2. Click Reject

Expected Result:
Status changes to REJECTED.

---

## TC-004 Leave Type Selection

Steps:
1. Select Casual Leave
2. Submit request

Expected Result:
Leave type is displayed in table.

---

## TC-005 Search Leave Request

Steps:
1. Enter employee name
2. Click Search

Expected Result:
Matching leave requests are displayed.

---

## TC-006 Dashboard Statistics

Steps:
1. Create leave requests
2. Approve/Reject some requests

Expected Result:
Dashboard counts update correctly.