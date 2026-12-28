//Class Computer 

class Computer{

    //playMusic is method 
    // public is a type of method 
    //void means nothing return playMusic method 
      public void playMusic(){
            System.out.println("Playing Music....");
      }

      //getMePen is method
            public String getMeAPen(int cost){

                if (cost >=10)
                    return "Pen";
                else 
                    return  "Noting";
            }

}




public class TJ_24_Methods {
    public static void main(String[] args) {

        //Create object of Computer class
        Computer obj = new Computer();
        //Computer is a like of reference variable type (int a=10) 
        //obj is reference variable of new Computer()  (created object of computer class)

        //call method of Computer class
        obj.playMusic();


        String str = obj.getMeAPen(9);
        //String str means retun type of getMeAPen is String
        // str is reference variable 
        // String is a type of str variable  
        System.out.println(str);
        
    }
}
