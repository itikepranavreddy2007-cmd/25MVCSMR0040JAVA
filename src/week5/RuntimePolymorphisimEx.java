package week5;
class pandudad{
    void laddu() {
        System.out.println("pandudad won");
    }
}
class pandu extends pandudad{
    void laddu(){
        System.out.println("pandu won");
    }
    void jumka(){
        System.out.println("jum jum thara jum jum thara jelabi yada chinoda");
    }

}
public class RuntimePolymorphisimEx {
    public static void main(String[] args){
//        pandudad obj= new pandudad();
        pandu obj1=new pandu();
        pandudad obj= new pandu();
        obj.laddu();
        obj1.jumka();
    }

}
/*
pandudad obj = new pandu();
reference          actual object

 */