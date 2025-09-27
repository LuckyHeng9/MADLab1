import java.util.Scanner

val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>();
val scanner = Scanner(System.`in`)
var studentCounter = 1
fun main() {
    do {
        showMenu()
        print("Enter choice (1-7): ")
        when (scanner.nextLine()) {
            "1" -> registerStudent()
            "2" -> createCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7" -> {
                println("Exiting... Goodbye!")
                break
            }
            else -> println("Invalid option. Try again.")
        }
    } while (true)
}

fun showMenu() {
    println("\n=== Student Course Registration System ===")
    println("1. Register new student")
    println("2. Create new course")
    println("3. Enroll student in course")
    println("4. View each course students")
    println("5. View all students")
    println("6. View all courses")
    println("7. Exit")

    println("")
    println("HOW TO USE:")
    println(" . Type a number (1-7) to select an option")
    println(" . Press Enter to confirm your choice")
    println(" . 7 or 'exit' to quit the application")
}

fun registerStudent() {
    val id = "ST%03d".format(studentCounter++)
    print("Enter your name: ")
    val name = scanner.nextLine()

    print("Enter your email (Optional): ")
    val emailInput = scanner.nextLine()
    val email = emailInput.ifBlank { null }

    print("Enter Student Major: ")
    val major = scanner.nextLine()

    val student = Student(id, name, email, major)
    students.add(student)
    println(" ✅ Student registered successfully: ${student.id} | ${student.name} | ${student.email ?: "No email" } | ${student.major}")
}

fun createCourse() {
    print("Enter course ID (e.g., CS101): ")
    val courseId: String = scanner.nextLine()

    print("Enter course name: ")
    val courseName = scanner.nextLine()

    print("Enter credits: ")
    val credits = scanner.nextLine().toIntOrNull() ?: 0

    val course = Course(courseId, courseName, credits)
    courses.add(course)
    println("Course $courseName created successfully!")
}

fun enrollStudentInCourse() {
    print("Enter student ID: ")
    val studentId = scanner.nextLine()
    print("Enter course ID: ")
    val courseId = scanner.nextLine()

    val student = students.find { it.id == studentId}
    val course = courses.find { it.courseId == courseId }

    if (student == null) {
        println("Student with ID $studentId not found.")
        return
    }
    if (course == null) {
        println("Course with ID $courseId not found.")
        return
    }
    if (enrollments.any { it.studentId == studentId && it.courseId == courseId }) {
        println("Student ${student.name} is already enrolled in ${course.courseName}.")
    } else {
        enrollments.add(Enrollment(studentId, courseId))
        println("✅ Student ${student.name}  enrolled in  ${course.courseName}.")
    }

}

fun viewCourseStudents() {
    print("Enter course ID:")
    val courseId = scanner.nextLine()

    val course = courses.find { it.courseId == courseId}

    if (courseId == null){
        println("Course with ID $courseId not found.")
        return
    }

    val enrollStudent = enrollments.filter { it.courseId == courseId }
        .mapNotNull { e -> students.find { it.id == e.studentId} }

    if (enrollStudent.isEmpty()){
        println("No students enrolled in ${course?.courseName}.")
    }else{
        println("Students enrolled in ${course?.courseName}:")
        enrollStudent.forEach { student ->
            println(" ${student.id} | ${student.name} | ${student.email ?:"No email"} | ${student.major}")
        }
    }
}

fun viewAllStudents() {
    if (students.isEmpty()) {
        println("No student registered.")
    } else {
        println("Registered Students:")
        students.forEach { s ->
            println("${s.id} | ${s.name} | ${s.major} | ${s.email ?: "No email"}")
        }
    }
}

fun viewAllCourses() {
    if (courses.isEmpty()) {
        println("No courses available.")
    } else {
        println("Available Courses:")
        courses.forEach { c ->
            println("${c.courseId} | ${c.courseName} | ${c.credits} credits")
        }
    }
}
