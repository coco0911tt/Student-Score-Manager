public class Student {
    private int id;
    private String name;
    private int score;
    private char gender;

    public Student(int id,String name,int score,char gender) {
        this.id = id;
        this.name = name;
        this.gender = gender;

        if (!setScore(score)) {
            this.score = 0;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public char getGender() {
        return gender;
    }

    public boolean setScore(int score) {
        if (score < 0 || score > 100) {
            return false;
        }

        this.score = score;
        System.out.println("成绩修改成功");
        return true;
    }

    public void printInfo() {
        System.out.println(
                "学号：" + id
                        + "，姓名：" + name
                        + "，性别：" + gender
                        + "，成绩：" + score
        );
    }
}