//import java.lang it is by default
import java.util.Scanner;// for others u need to include

public class week1 {
    public static void main(String[] args) {

//        System.out.print("what is ur name: ");
//        Scanner input=new Scanner(System.in);
//        String name=input.nextLine();//getline ga oxshash
//        System.out.print("How are you? "+name);


        //pr1
       // System.out.print("Adressers name:Zarina \nHouse number and street name: Yunusobod district \nCity: Tashkent \ncountry: Uzbekistan");

   //pr2
       // System.out.print("area:"+(4.5*7.9)+"\n perimetr:"+(2*(4.5+7.9)) );
//        double width=4.5;
//        double height =7.9;
//        double area = width*height;
//        double perimeter = 2*(width+height);
//        System.out.printf("area: %.2f\n",area);
//        System.out.print("perimeter: "+perimeter);

//System.out.print("Student portfolio Card\n***");
//Scanner sc=new Scanner(System.in);
//System.out.print("Student: ");
//String name = sc.nextLine();
//System.out.print("year of study: ");
//int year = sc.nextInt();
//System.out.print("total number of courses: ");
//int number=sc.nextInt();
//sc.nextLine();
//System.out.print("Faw course: ");
//String courses= sc.nextLine();
//sc.close();
        //pr4
//        Scanner sc = new Scanner(System.in);
//        System.out.print("radius:");
//        double radius=sc.nextDouble();
//        System.out.print("length:");
//        int length=sc.nextInt();
//        double PI=Math.PI;
//        double area=radius*radius*PI;
//        double volume=area*length;
//        System.out.printf("Area is %.2f\n",area);
//        System.out.printf("Volume is %.2f",volume);
//        Scanner sc=new Scanner(System.in);
//        System.out.println("driving distance: ");
//        double distance=sc.nextDouble();
//        System.out.println("miles per galoon: ");
//        double miles=sc.nextDouble();
//        System.out.println("cost per galoon: ");
//        double price=sc.nextDouble();
//        double cost=distance/miles*price;
//        System.out.printf("cost per galoon: %.2f\n",cost);

//        System.out.printf("%d %.6f %s%n %s%n %s%n %s%n %s%n",42,9.5,"good morning","name: ","age: ","year of study: ",
//               "dream job: ");
        //pr8
        Scanner input = new Scanner(System.in);
        int value=input.nextInt();
        int sum=0;
        while(value!=0){
            sum+=value%10;
            value=value/10;
        }
        System.out.println(sum);

     //   System.out.printf("right aligned number: %05d%n",123);
      //  System.out.printf("%3$c %2$c %1$c",'a','b','c');
      //  System.out.printf("%,d%n",1234567);
//        System.out.printf("----------------------------%n");
//        System.out.printf("  Java's Primitive Types%n  (printf table example)%n");
//        System.out.printf("----------------------------%n");
//        System.out.printf("|%-10s|%-10s|%-4s|%n","CATEGORY","NAME","BITS");
//        System.out.printf("----------------------------%n");
//        System.out.printf("|%-10s|%-10s|%04d|%n","Floating","double",64);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Floating","float",32);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Floating","long",64);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Integral","int",32);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Integral","char",16);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Integral","short",16);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Integral","byte",8);
//        System.out.printf("|%-10s|%-10s|%04d|%n","Boolean","boolean",1);
//        System.out.printf("----------------------------%n");

        //pr9
//        Scanner input = new Scanner(System.in);
//        int v1 = input.nextInt();
//        int v2 = input.nextInt();
//        int v3 = input.nextInt();
//        int max=Math.max(v1,Math.max(v2,v3));
//        int min=Math.min(v1,Math.min(v2,v3));
//        int middle=v1+v2+v3-(max+min);
//        System.out.println(max+","+middle+","+min);
    }
}
