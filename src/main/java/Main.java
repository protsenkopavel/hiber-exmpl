import entity.User;
import org.hibernate.cfg.Configuration;

void main() {
    Configuration cfg = new Configuration();
    cfg.configure();
    cfg.addAnnotatedClass(User.class);
    try (var sessionFactory = cfg.buildSessionFactory(); var session = sessionFactory.openSession()) {
        session.beginTransaction();

        session.persist();

        session.getTransaction().commit();
    }
}
