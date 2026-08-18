public class StudentScoreManager {
    public Student(){
        this("0","未知",0,"未知");
    }
    public Student(int ID,String name, int score, String gender){
        this.ID = ID;
        this.name = name;
        this.score = score;
        this.gender=gender;
    }
}
