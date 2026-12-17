public class Player {
    private String Nickname;
    private int level;

    public Player (int level,String Nickname) {
        this.level=level;
        this.Nickname=Nickname;
    }

    public Player(String Nickname,int level){
        this.level=level;
        this.Nickname=Nickname;
    }
public void setNickname(String Nickname){
    this.Nickname=Nickname;
}
    public void setLevel(int level){
        this.level=level;
    }
    public String getNickname(String Nickname){
        return this.Nickname;
    }
    public int getlevel(int level){
        return this.level;
    }
}
