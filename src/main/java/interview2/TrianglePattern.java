package interview2;

public class TrianglePattern {
    public static void main(String[] args) {
//        for(int i=0;i<10;i++){
//            Singleton instance = Singleton.getInstance();
//            System.out.println(instance);
//        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9-i-1;j++){
                System.out.print(" ");
            }
            for(int k=0;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
