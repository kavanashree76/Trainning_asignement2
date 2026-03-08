package module4;

public class StringTypesExample {
    public static void main(String[] args) {
        String s = "java";
        s.concat("programming");
        System.out.println("String: "+s);
        StringBuilder sb = new StringBuilder("java");
        sb.append("programming");
        System.out.println("StringBuilder: "+sb);
        StringBuffer sbf = new StringBuffer("java");
        sb.append("programming");
        System.out.println("StringBuilder: "+sb);

    }
}
