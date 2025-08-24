import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        StandardServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata metadata = new MetadataSources(serviceRegistry).addAnnotatedClasses(Student.class, Course.class, Department.class, Employee.class).getMetadataBuilder().build();
        SessionFactory sessionFactory = metadata.getSessionFactoryBuilder().build();
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        // Task 1 , так
        // як ми добавляємо новий клас як поле у Student,
        // та змінюємо конструктор то тут буде помилка тому закоментованний.
//        List<Student> students = new ArrayList<>();
//        students.add(new Student("vasya", "java"));
//        students.add(new Student("petya", "c++"));
//        students.add(new Student("kolya", "c#"));
//        students.forEach(session::persist);
//        Student student = session.get(Student.class, 1);
//        System.out.println(student);

        // Task 2
        Student student = new Student("vasya");
        Student student2 = new Student("petya");
        Student student3 = new Student("kolya");

        Course course = new Course("java", "Java Complex Course");
        Course course2 = new Course("python", "Python Complex Course");
        Course course3 = new Course("c++", "C++ Complex Course");

        student.addCourse(course);
        student.addCourse(course2);
        student2.addCourse(course3);
        student2.addCourse(course);
        student3.addCourse(course);
        student3.addCourse(course2);
        student3.addCourse(course3);
        session.persist(course);
        session.persist(course2);
        session.persist(course3);
        session.persist(student);
        session.persist(student2);
        session.persist(student3);

        List<Student> students = session.createQuery(
                        "select s from Course c join c.students s where c.id = :courseId",
                        Student.class
                )
                .setParameter("courseId", 1)
                .list();

        students.forEach(System.out::println);


        // Task 3
        Department departmentIT = new Department("IT");
        Department departmentHR = new Department("HR");

        departmentIT.addEmployee(new Employee("vasya", 2839));
        departmentIT.addEmployee(new Employee("petya", 3100));
        departmentIT.addEmployee(new Employee("petya", 1920));

        departmentHR.addEmployee(new Employee("katya", 1935));
        departmentHR.addEmployee(new Employee("nelya", 2350));
        departmentHR.addEmployee(new Employee("kolya", 1721));

        session.persist(departmentIT);
        session.persist(departmentHR);

        List<Employee> employeeList = session.createQuery("select e from Department d join d.employees e where d.name = :deptName ", Employee.class)
                .setParameter("deptName", "IT")
                .getResultList();
        employeeList.forEach(System.out::println);

        List<Employee> employeeFilteredSalaryDesc = session.createQuery("select e from Employee e where e.salary > :salaryF order by e.name desc", Employee.class)
                .setParameter("salaryF", 1800)
                .getResultList();
        employeeFilteredSalaryDesc.forEach(System.out::println);

        session.getTransaction().commit();
        session.close();
        sessionFactory.close();


    }
}