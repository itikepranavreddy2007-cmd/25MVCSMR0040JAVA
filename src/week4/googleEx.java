package week4;
class GoogleAccount{
    int id;
    String pwd;

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }
}

public class googleEx {
    public static void main(String[] args){
        GoogleAccount obj=new GoogleAccount(101,"rebel");
        obj.setPwd("darling");
    }
}
