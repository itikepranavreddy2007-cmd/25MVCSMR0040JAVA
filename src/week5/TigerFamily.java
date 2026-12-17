package week5;

class Sherni{

    void eatingGame(){
        System.out.println("Sherni won");
    }
}
class Pulibidda extends Sherni{
    void eatingGame(){
        System.out.println("pulibidda won");
    }
}
class Pulichinnabidda extends Sherni{
    void eatingGame(){
        System.out.println("pulichinnabidda won");
    }
}
public class TigerFamily {
    public static void main(String[] args){
        Sherni obj=new Pulichinnabidda();
        obj.eatingGame();
    }
}