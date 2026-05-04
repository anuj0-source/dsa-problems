class Main{
    public static void main(String[] args) {
//        for(int i=0; i<5; i++){
//            for (int k = 0; k < i; k++) {
//                System.out.print(" ");
//            }
//            for(int j=0; j<5-i; j++){
//
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        for(int i=0; i<4; i++){
            for(int j=0; j<4-(i+1); j++){
                System.out.print(" ");
            }

            for (int k = 0; k < i*2+1; k++) {
                System.out.print("*");
            }

            for (int l=0; l<4-(i+1); l++){
                System.out.print(" ");
            }
            System.out.println();

        }

        for(int i=0; i<3; i++){
            for(int j=0;j<i+1;j++){
                System.out.print(" ");
            }
            for (int j = 0; j < 5-(i*2); j++) {
                System.out.print("*");
            }
            for(int j=0;j<i+1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }




    }
}