class Proposal {
    private String proposal_code;
    private String proposal_title;
    private String proposal_text;
    private StatusProposal proposal_status;

    private Applicant applicant; 

    public Proposal(String code, String title, Applicant app) {
        this.proposal_code = code;
        this.proposal_title = title;
        this.applicant = app;

        this.proposal_status = StatusProposal.Waiting;
    }

    public void changeStatus(StatusProposal newStatus) {
        this.proposal_status = newStatus;
        System.out.println("สถานะเปลี่ยนเป็น: " + this.proposal_status);
    }

    public void viewProposal() {
        System.out.println("--- รายละเอียด Proposal ---");
        System.out.println("รหัส: " + proposal_code);
        System.out.println("เรื่อง: " + proposal_title);
        System.out.println("สถานะ: " + proposal_status);
        System.out.println("ผู้ยื่น: " + applicant.getName());
        System.out.println("-------------------------");
    }
}