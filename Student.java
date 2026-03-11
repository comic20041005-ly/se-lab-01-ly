public class Student {
    // 属性 (Attributes)
    private String name;
    private String id;

    // 构造方法：用于在创建对象时录入信息
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // 方法 (Method)：显示学生信息
    public void display() {
        System.out.println("------ 学生信息 ------");
        System.out.println("姓名: " + name);
        System.out.println("学号: " + id);
        System.out.println("----------------------");
    }

    // 主方法：程序的入口，用于测试我们写的类
    public static void main(String[] args) {
        Student myStudent = new Student("李宇", "2023404808");
        myStudent.display();
    }
}
