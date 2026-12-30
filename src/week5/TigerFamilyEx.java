package week5;

class Sherni {

    void eatingGame(){
        System.out.println("Sherni won");
    }

}

class PuliBidda extends Sherni{
    void eatingGame(){
        System.out.println("SherniChinnaBidda won");
    }
}

class SherniChinnaBidda extends Sherni{
    void eatingGame(){
        System.out.println("SherniChinnaBidda won");
    }

}
public class TigerFamilyEx {
    public static void main(String[] args) {

        Sherni obj = new SherniChinnaBidda();
        obj.eatingGame();
    }
}
