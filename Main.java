public class Main {

   public static void main(String []args) {
      System.out.println("Welcome to Magic 8 Ball 🎱🔮! Ask your question...");

      // Generate a random integer btwn 1-10
      double num = (int) ((Math.random()* 10)+ 1);
      // COIN TOSS
      double luck = Math.random();
      System.out.println(num);

      if (num == 10){
         System.out.println("In your dreams");
      }
      else if ( num == 9){
         System.out.print(" I guess...");
            if(luck >= 0.5){
               System.out.println("LUCKY!!");
            }
            else if (luck < 0.5){
               System.out.println("uh oh!!");
            }
      }
      else if (num == 8){
         System.out.print("OF COURSE!!!");
      }
      else if (num == 7){
         System.out.print("YASSSSS");
      }
      else if (num == 6){
         System.out.print("Try again LOSERRR");
      }
      else if (num == 5){
         System.out.print("idk");
      }
      else if (num == 4){
         System.out.print("no.");
      }
      else if (num == 3){
         System.out.print("most likely");
      }
      else if (num == 2){
         System.out.print("shake again");
      }
      else if (num == 1){
         System.out.print("no, but don't be mad at me");
      }

      



   } // close main method
} // close class
