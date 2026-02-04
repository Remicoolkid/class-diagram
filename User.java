class User extends Login {
    private int user_id;
    private int department_id;
    private String user_username;
    private String user_password;
    private String user_name;
    private Gender user_gender;
    private String user_email;
    private RoleUser user_role;

    private Department department; 

    public User(int uid, String uname, String pass, String name, RoleUser role) {
        this.user_id = uid;
        this.user_username = uname;
        this.user_password = pass;
        this.username = uname;
        this.user_name = name;
        this.user_role = role;
    }

    public void userLogin() {
        System.out.println("User: " + user_name + " กำลังล็อกอิน...");
    }

    public void addProposal() {
        System.out.println(user_name + " กำลังสร้าง Proposal ใหม่...");
    }

    public void setDepartment(Department d) {
        this.department = d;
    }
}