class Report {
    private int Report_code;

    private Proposal proposal;

    public Report(int code, Proposal p) {
        this.Report_code = code;
        this.proposal = p;

    }

    public void createReports() {
        System.out.println(">> สร้างรายงานรหัส " + Report_code + " เรียบร้อย");
    }
}