import models.Car;
import models.Type;
import models.Word;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        StandardServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata metadata = new MetadataSources(serviceRegistry).addAnnotatedClasses(Word.class,Car.class).getMetadataBuilder().build();
        SessionFactory sessionFactory = metadata.getSessionFactoryBuilder().build();
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        List<Word> words = new ArrayList<>();
        words.add(new Word("asd"));
        words.add(new Word("bsa"));
        words.add(new Word("bsd"));
        words.forEach(session::persist);

        List<String> values = session.createQuery("select w.wordValue from Word w", String.class).list();

        values.forEach(System.out::println);

        List<Car> cars = new ArrayList<>();
        cars.add(new Car("toyota", Type.PETROL,200,2014,2011));
        cars.add(new Car("Mazda", Type.PETROL,190,3100,2003));
        cars.add(new Car("BMW", Type.DIESEL,230,2300,2013));
        cars.forEach(session::persist);

        List<Car> carsFromDb = session.createQuery("from Car", Car.class).list();
        carsFromDb.forEach(System.out::println);


        session.getTransaction().commit();
        session.close();
        sessionFactory.close();


    }

}