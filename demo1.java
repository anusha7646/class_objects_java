import java.io.*;//with parameter with return type

class student
{
   public String add(int a)
   {
     if(a%2!=0)
     {
        return("Odd");
     }
     else
     {
        return("Even");
     }
   }
   
}
class demo1
{
  public static void main(String []args)
  {
    student s1=new student();
    String result=s1.add(10);
    System.out.println(result);
  }
}