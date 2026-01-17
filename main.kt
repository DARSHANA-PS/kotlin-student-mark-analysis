import java.util.Scanner;
class Student(val name: String, val mark: Int)
{
    fun result(): String{
        if (mark>40)
            return "Pass"
        else
            return "Fail"
    }
}
fun validate(name: String="Darshana",mark:Int=0)
{
    val student=Student(name,mark)
    println("Student name:${student.name}")
    println("Student mark:${student.mark}")
    println("Result:${student.result()}")
}
fun main()
{
    val sc=Scanner(System.`in`)
    print("Enter you name: ")
    val name=sc.nextLine()
    print("Enter your mark: ")
    val mark=sc.nextInt()
    validate(name,mark)
}