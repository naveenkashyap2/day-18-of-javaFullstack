//----------------------------------------Static and Final ------------------------------------\\

public class day18 {
     public static void main(String[] args) {
    //     Student s1 = new Student("Naveen",21,32);
    //     Student s2 = new Student("Anit", 22, 33);

    //     //Student.college = "AIT kanpur";

    //     System.out.println(s1.name + " , " + s1.age + " , " + s1.rollNumber + " , " + s1.college);
    //     System.out.println(s2.name + " , " + s2.age + " , " + s2.rollNumber + " , " + s2.college);



    Random r1 = new Random();
    System.out.println(r1.PI);


    final int x;
    x = 10;
   
    System.out.println(x);

      }
}

class Random{
    final double PI = 3.14;
}



// class Student{
//     String name;
//     int age;
//     int rollNumber;
//     static String college;

//     Student (String name, int age, int rollNumber){
//         this.name = name;
//         this.age = age;
//         this.rollNumber = rollNumber;

//         //--------------------------------------Static Block-------------------------------\\
        
        
       
//     }
//     static{
//             college = "-> AIT Kanpur <-";
//         }



//         //------------------------------Final---------------------------------\\
// }
