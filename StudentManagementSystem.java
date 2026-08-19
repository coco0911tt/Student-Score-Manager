//实体类 + 管理类 + 数据容器 + 菜单循环 + CRUD方法 + 辅助方法
//启动
//↓
//显示菜单
//↓
//输入选项
//↓
//执行对应功能
//↓
//再次显示菜单
//↓
//用户选择退出
import java.util.Scanner;

public class StudentManagementSystem {
    private static final int MAX_STUDENTS = 100;
    private final Student[] students = new Student[MAX_STUDENTS];
    private int studentCount = 0;
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();

        system.run();
    }

    public void run() {
        System.out.println("学生成绩管理系统启动成功");
        int choice;
        do {
            showMenu();
            choice=scanner.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    deleteStudent();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    queryStudent();
                    break;
                case 5:
                    displayAllStudents();
                    break;
                case 6:
                    calculateAverage();
                    break;
                case 7:
                    sortscore();
                    break;
                case 0:
                    System.out.println("系统已退出");
                    break;
                default:
                    System.out.println("没有这个功能");
            }
        }while(choice != 0);
        scanner.close();
    }

    private void addStudent() {
        if (studentCount >= students.length) {
            System.out.println("学生数量已达到上限");
            return;
        }
        studentCount++;

        System.out.println("请输入学生信息（学号 姓名 成绩 性别）：");
        int id = scanner.nextInt();
        String name = scanner.next();
        int score = scanner.nextInt();
        char gender = scanner.next().charAt(0);
        Student student = new Student(id, name, score, gender);
        students[studentCount - 1] = student;

        System.out.println("学生添加成功");
    }

    private void deleteStudent() {
        if (studentCount == 0) {
            System.out.println("没有学生信息");
            return;
        }
        System.out.println("请输入要删除的学生学号：");
        int id = scanner.nextInt();
        int index = findStudentIndexById(id);
        if (index == -1) {
            System.out.println("未找到该学生");
            return;
        }
        for (int i = index; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }
        students[studentCount - 1] = null;
        studentCount--;
        System.out.println("学生删除成功");
    }

    private void updateStudent() {
        System.out.println("请输入要修改成绩的学生学号：");
        int id = scanner.nextInt();
        int index = findStudentIndexById(id);
        if (index == -1) {
            System.out.println("未找到该学生");
            return;
        }
        System.out.println("请输入新的成绩：");
        int newScore = scanner.nextInt();
        if (students[index].setScore(newScore)) {
            System.out.println("成绩修改成功");
        } else {
            System.out.println("成绩修改失败");
        }
    }

    private void queryStudent() {
        System.out.println("请输入要查询的学生学号：");
        int id = scanner.nextInt();
        int index = findStudentIndexById(id);
        if (index == -1) {
            System.out.println("未找到该学生");
            return;
        }
        students[index].printInfo();
    }

    private void displayAllStudents() {
        if (studentCount==0) {
            System.out.println("没有学生信息");
            return;
        }
        for (int i=0;i<studentCount;i++) {
            students[i].printInfo();
        }
    }

    private int findStudentIndexById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return i;
            }
        }

        return -1;
    }

    private void calculateAverage(){
        int totalScore=0;
        if(studentCount==0){
            System.out.println("请添加学生信息");
            return;
        }
        for(int i=0;i<studentCount;i++){
            totalScore+=students[i].getScore();
        }
        System.out.println("平均成绩为："+(totalScore/studentCount));
    }

    private void sortscore(){
        for(int i=0;i<studentCount-1;i++){
            for(int j=0;j<studentCount-1;j++){
                if(students[j].getScore()<students[i].getScore()){
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
        displayAllStudents();
    }

    private void showMenu() {
        System.out.println("=== 学生成绩管理系统 ===");
        System.out.println("1. 添加学生");
        System.out.println("2. 删除学生");
        System.out.println("3. 修改学生信息");
        System.out.println("4. 查询学生信息");
        System.out.println("5. 显示所有学生信息");
        System.out.println("6. 计算平均成绩");
        System.out.println("7. 按成绩排序");
        System.out.println("0. 退出系统");
        System.out.print("请选择操作: ");
    }



}