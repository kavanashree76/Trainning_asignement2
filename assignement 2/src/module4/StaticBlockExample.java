package module4;

import javax.imageio.stream.ImageInputStream;

public class StaticBlockExample {
    static {
        System.out.println("static block excuted");
    }

    public static void main(String[] args) {
        System.out.println("main method exceuted");
    }
}
