package JAVA学习;
import java.time.LocalDate;

/**
 * 员工类，包含10个属性和5个业务方法
 */
public class Employee {
    // ---------- 10个属性 ----------
    private int id;                 // 员工ID
    private String name;            // 姓名
    private int age;                // 年龄
    private String gender;          // 性别
    private String department;      // 部门
    private String position;        // 职位
    private double salary;          // 薪资
    private LocalDate hireDate;     // 入职日期
    private String phoneNumber;     // 电话号码
    private String email;           // 邮箱

    // ---------- 构造方法 ----------
    public Employee(int id, String name, int age, String gender, String department,
        String position, double salary, LocalDate hireDate,
        String phoneNumber, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // 为方便子类访问，提供protected的getter（子类可调用）

    protected int getId() { return id; }
    protected String getName() { return name; }
    protected int getAge() { return age; }
    protected String getGender() { return gender; }
    protected String getDepartment() { return department; }
    protected String getPosition() { return position; }
    protected double getSalary() { return salary; }
    protected LocalDate getHireDate() { return hireDate; }
    protected String getPhone() { return phoneNumber; }
    protected String getEmail() { return email; }
   

   // 提供public的setter供外部修改（如updateEmail）
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setDepartment(String department) { this.department = department; }
    public void setPosition(String position) { this.position = position; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    public void setSalar(double salary) { this.salary = salary; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phoneNumber) { this.phoneNumber = phoneNumber; }

    
    // ---------- 5个业务方法 ----------

    /**
     * 方法1：工作行为
     */
    public void work() {
        System.out.println(name + " is working as a " + position + " in " + department + " department.");
    }

    /**
     * 方法2：请假
     * @param days 请假天数
     */
    public void takeLeave(int days) {
        System.out.println(name + " has applied for " + days + " days of leave.");
    }

    /**
     * 方法3：计算奖金
     * @param performanceFactor 绩效系数（0.0 ~ 2.0）
     * @return 奖金金额
     */
    public double calculateBonus(double performanceFactor) {
        double bonus = salary * 0.1 * performanceFactor; // 假设奖金为月薪的10%乘以绩效系数
        System.out.println(name + "'s bonus is: " + bonus);
        return bonus;
    }

    /**
     * 方法4：更新邮箱
     * @param newEmail 新邮箱地址
     */
    public void updateEmail(String newEmail) {
        this.email = newEmail;
        System.out.println(name + "'s email has been updated to: " + newEmail);
    }

    /**
     * 方法5：显示员工基本信息
     */
    public void displayInfo() {
        System.out.println("===== Employee Information =====");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Position: " + position);
        System.out.println("Salary: " + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("=================================");
    }
    // 接口1：可晋升
public interface Promotable {
    void promote(String newPosition, double salaryRaise);
}

// 接口2：可培训
public interface Trainable {
    void attendTraining(String courseName);
}

// 接口3：可评估
public interface Evaluable {
    double evaluatePerformance();
}


// PromotionHandler 实现 Promotable
public static class PromotionHandler implements Promotable {
    @Override
    public void promote(String newPosition, double salaryRaise) {
        System.out.println("Employee promoted to " + newPosition + " with salary raise: " + salaryRaise);
    }
}

// TrainingCenter 实现 Trainable
public static class TrainingCenter implements Trainable {
    @Override
    public void attendTraining(String courseName) {
        System.out.println("Employee attending training course: " + courseName);
    }
}

// PerformanceReview 实现 Evaluable
public static class PerformanceReview implements Evaluable {
    @Override
    public double evaluatePerformance() {
        double score = Math.random() * 100;
        System.out.println("Performance score: " + score);
        return score;
    }
}

}






