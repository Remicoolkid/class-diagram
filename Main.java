public class Main {
    public static void main(String[] args) {
        System.out.println("=== เริ่มทดสอบระบบ ===");

        Department itDept = new Department(101, "IT Department");
        itDept.insertDepartment();

        User user1 = new User(1, "somchai01", "1234", "Somchai", RoleUser.Manager);
        user1.setDepartment(itDept);
        user1.userLogin();

        Applicant app1 = new Applicant(500, "Mr. Customer A", "Programmer");


        Proposal prop1 = new Proposal("P001", "ขอซื้อคอมพิวเตอร์ใหม่", app1);
        user1.addProposal();
        
        prop1.viewProposal();
        prop1.changeStatus(StatusProposal.Accepted);
        prop1.viewProposal();

        Report rep1 = new Report(999, prop1);
        rep1.createReports();
    }
}