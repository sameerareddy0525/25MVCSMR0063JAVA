package week4;

class mom{
    void hair(){
        System.out.println("black");
    }

}

class Sister extends mom{
    void doctor(){
        System.out.println("i am doctor");
    }

}

class Brother extends mom{

}


public class hierarichalEx {
    public static void main(String[] args) {

        Sister obj = new Sister();
        obj.hair();
        obj.doctor();
    }
}
