package com.training;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import com.training.dao.StudentDao;
import com.training.dao.impl.StudentDaoImpl;
import com.training.entities.Student;
import com.training.util.StudentUtil;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//import org.hibernate.Session;
//import org.hibernate.Transaction;
//
//import com.training.entities.Student;
//import com.training.util.HibernateUtil;

public class App {
	public static void main(String[] args) throws NumberFormatException, IOException {

//        Session session = HibernateUtil
//                .getSessionFactory()
//                .openSession();
//
//        Transaction tx = session.beginTransaction();
//        Student stu=new Student("Priyanshi Keshari",12345645L,"priyanhi@gmail.com",
//        "Priy@2000", 'F', 99.4f, 2.47, true,LocalDate.of(2003, 04, 22), null);
//        session.persist(stu);
//        tx.commit();
//
//        session.close();
		int choice = 0;
		StudentDao dao = new StudentDaoImpl();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		do {
			System.out.println("""
					1. Add Student
					2. Update Student
					3. Delete Student
					4. Get Student by Email
					5. Get All Students
					0. Exit
					""");

			try {
				choice = Integer.parseInt(br.readLine());
			} catch (Exception e) {
				System.out.println("Invalid input");
				continue;
			}

			switch (choice) {

			/* ----------- ADD STUDENT ----------- */
			case 1:
				int insertedStuId = dao.addStudent(StudentUtil.inputStudent(br));
				if (insertedStuId > 0)
					System.out.println("Student added.");
				else
					System.out.println("Failed.");
				break;

			/* ----------- UPDATE STUDENT ----------- */
			case 2:
				try {
					System.out.print("Enter id: ");
					int uid = Integer.parseInt(br.readLine());

					boolean updated = dao.editStudent(uid, StudentUtil.inputStudent(br));

					if (updated)
						System.out.println("Student updated.");
					else
						System.out.println("Student not found.");
				} catch (Exception e) {
					System.out.println("Invalid input");
				}
				break;

			/* ----------- DELETE STUDENT ----------- */
			case 3:
				try {
					System.out.print("Enter id: ");
					int did = Integer.parseInt(br.readLine());

					boolean deleted = dao.deleteStudentById(did);

					if (deleted)
						System.out.println("Student deleted.");
					else
						System.out.println("Student not found.");
				} catch (Exception e) {
					System.out.println("Invalid input");
				}
				break;

			/* ----------- GET STUDENT BY EMAIL ----------- */
			case 4:
				try {
					System.out.print("Enter email: ");
					String email = br.readLine();

					Student student = dao.getStudentByEmail(email);

					if (student != null)
						System.out.println(student);
					else
						System.out.println("Student not found.");
				} catch (Exception e) {
					System.out.println("Error");
				}
				break;

			/* ----------- GET ALL STUDENTS ----------- */
			case 5:
				List<Student> students = dao.getAllStudents();

				if (students == null || students.isEmpty()) {
					System.out.println("No students found.");
				} else {
					System.out.println("\n------ STUDENT LIST ------");

					for (Student s : students) {
						System.out.println(s);
					}
				}
				break;

			case 0:
				System.out.println("Exit");
				break;

			default:
				System.out.println("Invalid choice");
			}

		} while (choice != 0);
	}

}
