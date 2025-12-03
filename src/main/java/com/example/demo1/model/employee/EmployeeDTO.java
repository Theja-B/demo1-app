package com.example.demo1.model.employee;


public class EmployeeDTO {

    private Long id;
    private String name;
    private String email;
    private String mobile;
    private Double salary;
    private String department;
    private String city;
    private Integer age;

    public EmployeeDTO() {}

    public EmployeeDTO(Long id, String name, String email, String mobile,
                       Double salary, String department, String city, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.salary = salary;
        this.department = department;
        this.city = city;
        this.age = age;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
