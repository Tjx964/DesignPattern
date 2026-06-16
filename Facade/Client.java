package Facade;

public class Client {
    public static void main(String[] args) {

        GeneralSwitchFacade facade = new GeneralSwitchFacade();

        facade.off();

        facade.on();
    }
}
