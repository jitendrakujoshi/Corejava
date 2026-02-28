public class AustralianTrafic implements CentralTrafic {

    public void greenGo() {
        System.out.println("Green means Go");
    }

    public void redStop() {
        System.out.println("Red means Stop");
    }

    public void yellowWait() {
        System.out.println("Yellow means Wait");
    }

    public static void main(String[] args) {

        AustralianTrafic at = new AustralianTrafic();

        at.greenGo();
        at.redStop();
        at.yellowWait();
    }
}