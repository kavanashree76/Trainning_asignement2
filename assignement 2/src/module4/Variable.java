package module4;
class StaticExample{
    static int count = 0;
    static void display(){
        System.out.println("count value: "+count);
    }
    public static void main(String[]args){
        count = 5;
        display();
    }
}
