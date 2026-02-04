class Applicant {
    private int applicant_id;
    private String applicant_name;
    private String applicant_job;
    
    public Applicant(int id, String name, String job) {
        this.applicant_id = id;
        this.applicant_name = name;
        this.applicant_job = job;
    }

    public String getName() {
        return applicant_name;
    }
}