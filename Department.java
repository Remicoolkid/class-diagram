class Department {
    private int department_id;
    private String department_name;

    public Department(int id, String name) {
        this.department_id = id;
        this.department_name = name;
    }

    public void insertDepartment() {
        System.out.println(">> เพิ่มแผนก: " + department_name + " เรียบร้อย");
    }
}