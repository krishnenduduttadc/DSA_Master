public class Test {

    public static void main(String a[]) throws InterruptedException {
//        String[] inputs = {
//                "A26B30313001",
//                "A26B30661001",
//                "A30L01333890"
//        };
//
//        for (String scanTxt : inputs) {
//            System.out.println(scanTxt + " = " +
//                    scanTxt.matches("^[A-Z][1-4][0-9][A-L][0-3][0-9][36]\\d{2}[0-9A-Z]{3}$"));
//        }


//        int x = 0;
//        int i = 1;
//        boolean flag = true;
//        while (i < 10) {
//            Thread.sleep(1000);
//            flag = !flag;
//            if (flag == false) {
//                flag = true;
//                x = x + 1;
//                System.out.println("Test " + x);
//                flag = false;
//            }
//            i++;
//        }


        Runnable tmp= new Runnable(){
            public void run(){
                try {
                    for (int i = 0; i < 5; i++) {
                        Thread.sleep(7000);
                        System.out.println("test");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        new Thread(tmp).start();

    }
}
