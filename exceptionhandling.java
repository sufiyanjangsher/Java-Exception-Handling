//exception
// class exceptionhandling{
//     public static void main(String arg[]){
//         int a=10;
//         int b=0;
//         int c=a/b;
//         System.out.println(c);
//     }
// }



//try - Risky code try block me likhte hain
//catch - Exception ko pakadta hai.
// class exceptionhandling{
//     public static void main(String arg[]){
//         int a=10;
//         try{
//             int b=a/0;
//         }
//         catch(Exception e){
//             System.out.println("error occurred");
//         }
//     }
// }


// class exceptionhandling{
//     public static void main(String arg[]){
//         String s=null;
//         try{
//             System.out.println(s.length());
//         }
//         catch(Exception e){
//             System.out.println("null error");
//         }
//     }
// }






//e
// class exceptionhandling{
//     public static void main(String arg[]){
//         int a=10;
//         try{
//             int b=a/0;
//         }
//         catch(Exception e){
//             System.out.println(e);
//         }
//     }
// }




//getMessage()
// class exceptionhandling{
//     public static void main(String arg[]){
//         int a=10;
//         try{
//             int b=a/0;
//         }
//         catch(Exception e){
//             System.out.println(e.getMessage());
//         }
//     }
// }





//multiple catch - Different exception ke liye different catch.
// class exceptionhandling{
//     public static void main(String arg[]){
//         String s=null;
//         try{
//             System.out.println(s.length());
//         }
//         catch(ArithmeticException e){
//             System.out.println("arith. erroe");
//         }
//         catch(NullPointerException e){
//             System.out.println("null erroe");
//         }
//     }
// }


//Multiple Exceptions in One Catch
// class exceptionhandling{
//     public static void main(String arg[]){
//         String s=null;
//         try{
//             System.out.println(s.length());
//         }
//         catch(ArithmeticException  | NullPointerException e){
//             System.out.println(" erroe");
//         }
        
//     }
// }





//finally block - Finally block hamesha execute hota hai.
//                Exception aaye ya na aaye.
// class exceptionhandling{
//     public static void main(String arg[]){
//         try{
//             int a=10/2;
//         }
//         catch(Exception e){
//             System.out.println("erroe");
//         }
//         finally{
//             System.out.println("always execute");
//         }

//     }
// }


// class exceptionhandling{
//     public static void main(String arg[]){
//         try{
//             int a=10/0;
//         }
//         catch(Exception e){
//             System.out.println("erroe");
//         }
//         finally{
//             System.out.println("always execute");
//         }

//     }
// }




//throw keyword - Khud exception create karne ke liye.
// class exceptionhandling{
//     public static void main(String arg[]){
//         int age=15;
//         if(age<18){
//             throw new ArithmeticException("not eliigible");
//         }
//     }
// }




//throws keyword
// class exceptionhandling{
//     static void check() throws Exception{
//         throw new Exception("erroe");
//     }
//     public static void main(String arg[]) throws Exception{
//         check();
//     }
// }





//user defined exception
class ageException extends Exception{
    ageException(String msg){
        super(msg);
    }
}
    class exceptionhandling{
        static void checkage(int age) throws ageException{
            if(age<18){
                throw new ageException("inavalid");
            }
            System.out.println("valid");
        }
    
    public static void main(String arg[]){
        try{
            checkage(15);
        } 
        catch(ageException e){
            System.out.println("exception caught");
            System.out.println(e.getMessage());
        }
    }
}
