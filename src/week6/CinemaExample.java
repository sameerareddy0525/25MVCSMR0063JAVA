package week6;

abstract class Endocinema{
    abstract void avatarTechnology();
}
class avatar extends Endocinema{

    @Override
    void avatarTechnology() {
        System.out.println("i love cinema");

    }
}

public class CinemaExample {
    public static void main(String[] args) {
        Endocinema obj = new avatar();
        obj.avatarTechnology();




    }
}