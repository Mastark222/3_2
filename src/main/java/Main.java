public class Main {
    public static void main(String[] args) {
        int width = 10;
        int height = 5;
        
        for (int row = 0; row < height; row++){
            for (int col = 0; col < width; col++) {
                if (col == 0 || col == width - 1 || row == 0 || row == height - 1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
    

            