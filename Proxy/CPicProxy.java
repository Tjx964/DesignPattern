package Proxy;


public class CPicProxy implements IShowPic {

    private CLocalPicShow realPic;

    @Override
    public void ShowPic(String name) {

        if (realPic == null) {
            realPic = new CLocalPicShow();
        }

        realPic.ShowPic(name);
    }
}
